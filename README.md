<div align="center">

# 🟨🟥 Ligue Tunisienne de Football
### Disciplinary Management System

*Every card counted. Every sanction traced. Every player accounted for.*

![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.6-6DB33F?logo=springboot&logoColor=white)
![Spring Cloud](https://img.shields.io/badge/Spring_Cloud-2025.1.1-6DB33F?logo=spring&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?logo=postgresql&logoColor=white)
![Eureka](https://img.shields.io/badge/Netflix_Eureka-Service_Discovery-E50914)
![React](https://img.shields.io/badge/React-18-61DAFB?logo=react&logoColor=black)
![Vite](https://img.shields.io/badge/Vite-5-646CFF?logo=vite&logoColor=white)

**Built by [Yassine Bouchoucha](https://github.com/) & [Ahmed Khalil Aloui](https://github.com/)**

</div>

---

## 🎯 The problem

In a football league, discipline is bookkeeping done under pressure. Referees hand out cards on Saturday, clubs find out on Monday, and by Wednesday nobody agrees on who is allowed to play on the weekend.

| Pain point | What it looks like on the ground |
|---|---|
| 📄 **Scattered records** | Cards live in match reports, spreadsheets and phone calls |
| 🟨 **Silent accumulation** | A player quietly reaches 4 yellow cards and nobody notices until it's too late |
| ⛔ **Unclear sanctions** | Who is suspended, for how long, and for which match? |
| 🏟 **Clubs left guessing** | Teams can't check their own players' status without calling the federation |

## ✅ The solution

One platform that gives the league a single, live source of truth for its competition and its discipline:

- 🏆 **Leagues and seasons**: the competitions being run.
- 🛡 **Clubs**: every team and the league it belongs to.
- 👤 **Players**: each squad member with their yellow and red card counts and suspension status.
- 📅 **Matches**: fixtures and scores.
- ⚖️ **Sanctions**: who was punished, for what, for how long, and in which match.

A **home dashboard** (the *Feuille de match*) answers the questions people actually ask: *what were the latest results, who is suspended right now, and what were the latest sanctions?*

---

## ⚖️ Sanction management

The heart of the project is a dedicated **Sanction microservice**. A sanction is a first-class record that ties a **player** to a **match** with a **type**, a **duration** and a **date**, so every suspension can be traced back to the incident that caused it.

```mermaid
erDiagram
    LIGUE   ||--o{ EQUIPE   : "has"
    EQUIPE  ||--o{ JOUEUR   : "fields"
    EQUIPE  ||--o{ MATCH    : "plays (home / away)"
    JOUEUR  ||--o{ SANCTION : "receives"
    MATCH   ||--o{ SANCTION : "occurs in"

    LIGUE    { int id PK  string name  string saison }
    EQUIPE   { int id PK  string nom  string ville  int idLigue }
    JOUEUR   { int idJoueur PK  string nomJoueur  string prenomJoueur  int nbCartonsJaunnes  int nbCartonsRouges  boolean suspendu  int equipeId }
    MATCH    { int idMatch PK  datetime date  string score  int equipe1Id  int equipe2Id }
    SANCTION { int idSanction PK  string sanctionType  string sanctionDescription  date sanctionDate  string sanctionDuree  int idJoueur  int idMatche }
```

### How a card becomes a sanction

```mermaid
flowchart LR
    A[🟨 Referee issues card] --> B[Staff adds the card<br/>in one click]
    B --> C{Threshold reached<br/>or red card?}
    C -- No --> D[✅ Player stays Active]
    C -- Yes --> E[Federation records a Sanction<br/>type · duration · match · date]
    E --> F[⛔ Player marked Suspended]
    F --> G[Visible on the home dashboard<br/>under 'Joueurs suspendus']
```

### Typical disciplinary cases

| Situation | How it is recorded |
|---|---|
| Straight red card | Red card count +1, then a sanction with its duration (e.g. *2 matchs*) |
| Accumulated yellows | Yellow count +1 per card, then a sanction of type *accumulation de cartons* (e.g. *1 match*) |
| Suspended player | `suspendu` flag set, listed on the home dashboard with their cards |
| Every sanction | Linked to the **player** and the **match** where it happened, so it can always be traced back |

> **Current scope:** card counts, the `suspendu` flag and sanctions are recorded through the API, and the dashboard lists suspended players and the latest sanctions. Fully automatic suspension (the backend flipping `suspendu` when a threshold is crossed) is on the [roadmap](#-roadmap).

---

## 🏗 Architecture

A **microservices** architecture: each business domain is its own Spring Boot service with its own PostgreSQL database, discovered through Eureka and exposed through a single API Gateway.

```mermaid
flowchart TB
    UI["🖥 Frontend :5173<br/>React 18 + Vite"]
    GW["🚪 API Gateway :9990<br/>Spring Cloud Gateway"]
    EU["📒 Service Registry :8765<br/>Netflix Eureka"]

    subgraph Services["Business microservices (dynamic ports)"]
        L["🏆 Ligue<br/>/api1"]
        E["🛡 Équipe<br/>/api2"]
        J["👤 Joueur<br/>/api3"]
        M["📅 Match<br/>/api4"]
        S["⚖️ Sanction<br/>/api5"]
    end

    DB1[("PostgreSQL<br/>liguemanagement")]
    DB2[("PostgreSQL<br/>equipeManagement")]
    DB3[("PostgreSQL<br/>JoueurManagement")]
    DB4[("PostgreSQL<br/>MatchManagement")]
    DB5[("PostgreSQL<br/>SanctionManagement")]

    UI -->|REST / JSON<br/>Vite dev proxy| GW
    GW -. discovers .-> EU
    GW -->|lb://| L & E & J & M & S
    L & E & J & M & S -. register .-> EU
    L --> DB1
    E --> DB2
    J --> DB3
    M --> DB4
    S --> DB5
```

### Why this design?

- **One service, one job.** The sanction logic can evolve without touching players or matches.
- **Database per service.** Data is owned by exactly one service; services refer to each other only by id (`equipeId`, `idJoueur`, `idMatche`).
- **Zero hard-coded addresses.** Services start on random ports (`server.port: 0`) and find each other through Eureka. The gateway routes with load-balanced `lb://` URIs.
- **A single entry point.** The frontend only ever talks to `localhost:9990`.

### Request flow

```mermaid
sequenceDiagram
    participant UI as Frontend
    participant GW as API Gateway :9990
    participant EU as Eureka :8765
    participant JS as Joueur service
    participant DB as PostgreSQL

    UI->>GW: PUT /api3/joueurs/3/cartons-rouges/1
    GW->>EU: Where is JoueurManagement?
    EU-->>GW: instance @ random port
    GW->>JS: forward request
    JS->>DB: UPDATE joueur SET nb_cartons_rouges = 1
    DB-->>JS: ok
    JS-->>GW: true
    GW-->>UI: true
```

---

## 🔌 API reference

All routes go through the gateway at `http://localhost:9990`.

<details>
<summary><b>🏆 Ligue</b> · <code>/api1/ligues</code></summary>

| Method | Path | Description |
|---|---|---|
| GET | `/api1/ligues` | List all leagues |
| GET | `/api1/ligues/{id}` | Get one league |
| GET | `/api1/ligues/nom/{nom}` | Search by name |
| GET | `/api1/ligues/saison/{saison}` | Search by season |
| POST / PUT / DELETE | `/api1/ligues[/{id}]` | Create / update / delete |
</details>

<details>
<summary><b>🛡 Équipe</b> · <code>/api2/equipes</code></summary>

| Method | Path | Description |
|---|---|---|
| GET | `/api2/equipes` | List all clubs |
| GET | `/api2/equipes/{id}` | Get one club |
| GET | `/api2/equipes/search/by-name?name=` | Search by name |
| GET | `/api2/equipes/search/by-ville?ville=` | Search by city |
| GET | `/api2/equipes/search/by-ligue?idLigue=` | Clubs of a league |
| POST / PUT / DELETE | `/api2/equipes[/{id}]` | Create / update / delete |
</details>

<details>
<summary><b>👤 Joueur</b> · <code>/api3/joueurs</code></summary>

| Method | Path | Description |
|---|---|---|
| GET | `/api3/joueurs` | List all players |
| GET | `/api3/joueurs/{id}` | Get one player |
| GET | `/api3/joueurs/par-equipe?equipeId=` | Players of a club |
| GET | `/api3/joueurs/recherche?nom=&prenom=` | Search by name |
| PUT | `/api3/joueurs/{id}/cartons-jaunes/{n}` | Set yellow card count |
| PUT | `/api3/joueurs/{id}/cartons-rouges/{n}` | Set red card count |
| POST / PUT / DELETE | `/api3/joueurs[/{id}]` | Create / update / delete |
</details>

<details>
<summary><b>📅 Match</b> · <code>/api4/matchs</code></summary>

| Method | Path | Description |
|---|---|---|
| GET | `/api4/matchs` | List all matches |
| GET | `/api4/matchs/{id}` | Get one match |
| GET | `/api4/matchs/equipe1/{id}` | Matches as home team |
| GET | `/api4/matchs/equipe2/{id}` | Matches as away team |
| POST / PUT / DELETE | `/api4/matchs[/{id}]` | Create / update / delete |
</details>

<details open>
<summary><b>⚖️ Sanction</b> · <code>/api5/sanctions</code></summary>

| Method | Path | Description |
|---|---|---|
| GET | `/api5/sanctions` | List all sanctions |
| GET | `/api5/sanctions/{id}` | Get one sanction |
| GET | `/api5/sanctions/joueur/{id}` | Sanction history of a player |
| GET | `/api5/sanctions/match/{id}` | Sanctions issued in a match |
| POST / PUT / DELETE | `/api5/sanctions[/{id}]` | Create / update / delete |
</details>

---

## 🛠 Technologies

| Layer | Technology |
|---|---|
| **Language** | Java 21 |
| **Framework** | Spring Boot 4.0.6, Spring Web MVC, Spring Data JPA (Hibernate) |
| **Microservices** | Spring Cloud 2025.1.1 |
| **Service discovery** | Netflix Eureka (server + clients) |
| **API gateway** | Spring Cloud Gateway (WebMVC) with Spring Cloud LoadBalancer |
| **Database** | PostgreSQL, one database per service, schema managed by Hibernate `ddl-auto=update` |
| **Build** | Maven (wrapper included in every module) |
| **Frontend** | React 18, Vite 5, plain CSS (no UI framework), hash routing, `fetch` API client |
| **Tooling** | IntelliJ IDEA |

---

## 📁 Project structure

```text
projinteg/
├── ServiceRegistry/        # Eureka server                     :8765
├── apiGateway/             # Single entry point                :9990
├── leagueservice/          # Ligue microservice                /api1
├── equipeservice/          # Équipe (club) microservice        /api2
├── joueurmanagement/       # Joueur (player & cards)           /api3
├── matchmanagement/        # Match microservice                /api4
├── sanctionmanagement/     # Sanction microservice             /api5
└── frontend/               # React + Vite app                  :5173
    ├── vite.config.js      # Dev proxy /api1 … /api5 → gateway
    └── src/
        ├── App.jsx         # Shell, navigation, data loading, service-down banner
        ├── Dashboard.jsx   # "Feuille de match" home page
        ├── Crud.jsx        # Generic list / search / create / edit / delete screen
        ├── resources.js    # Declarative description of the 5 microservices
        ├── api.js          # Tiny fetch wrapper (list · create · update · remove · put)
        └── styles.css      # Chalk-and-turf design system
```

Every business service follows the same layered layout:

```text
src/main/java/dsi/<service>/
├── controllers/    # REST endpoints
├── Services/       # Business logic (interface + implementation)
├── repositories/   # Spring Data JPA repositories
└── entities/       # JPA entities
```

---

## 🖥 The interface

A pitch-side look: a **turf-green** sidebar, **chalk-white** paper, and the two colours every referee carries, **card yellow** and **card red**, reserved for what matters most.

> 📸 Add your screenshots to `docs/screenshots/` and they will show up here.

| Home: *Feuille de match* | Players |
|:---:|:---:|
| ![Home](docs/screenshots/home.png) | ![Players](docs/screenshots/players.png) |
| **Sanctions** | **Service-down banner** |
| ![Sanctions](docs/screenshots/sanctions.png) | ![Banner](docs/screenshots/banner.png) |

### What it does

| Feature | Details |
|---|---|
| 🏠 **Home dashboard** | Totals for leagues, clubs and players, the 6 latest fixtures with scores, everyone currently suspended with their cards, and the 5 latest sanctions |
| 🗂 **Five resource screens** | Leagues, Clubs, Players, Matches and Sanctions, each with live row counts in the sidebar |
| 🔍 **Search** | Instant filtering on every list |
| ✏️ **Full CRUD** | Create, edit and delete with a confirmation prompt |
| 🟨🟥 **One-click cards** | Add a yellow or red card to a player straight from the list; it calls `PUT /api3/joueurs/{id}/cartons-jaunes/{n}` (or `cartons-rouges`) |
| 🔗 **Smart relations** | Foreign keys such as `equipeId`, `idLigue` and `idJoueur` are picked from dropdowns and displayed as names, never as raw ids |
| 🩺 **Resilient to outages** | Each service is fetched independently. If one is down, the others keep working and a banner names the missing service with a *Retry* button |
| ♿ **Accessible** | Landmarks, `aria-current` on navigation, visible focus rings and screen-reader labels |

### A frontend that describes itself

The interface is **data-driven**. Instead of writing five near-identical screens, every microservice is described once in `resources.js`: its endpoint, id field, form fields and how a row is labelled.

```js
sanctions: {
  path: '/api5/sanctions', id: 'idSanction', title: 'Sanctions',
  fields: [
    { n: 'idJoueur',      l: 'Joueur', t: 'ref', ref: 'joueurs', req: true },
    { n: 'idMatche',      l: 'Match',  t: 'ref', ref: 'matchs',  req: true },
    { n: 'sanctionType',  l: 'Type',   t: 'text', req: true },
    { n: 'sanctionDuree', l: 'Durée',  t: 'text', ph: '3 matchs' },
    { n: 'sanctionDate',  l: 'Date',   t: 'date', req: true },
  ],
}
```

A single generic `Crud.jsx` renders the list, the form and the relations from that description, so **adding a sixth microservice to the UI is about ten lines of config**.

### No CORS headaches

In development, the Vite server proxies `/api1` to `/api5` to the gateway, so the browser only ever talks to `localhost:5173` (same origin).

```js
// vite.config.js
const proxy = Object.fromEntries(
  [1, 2, 3, 4, 5].map((n) => [`/api${n}`, { target: gateway, changeOrigin: true }])
);
```

---

## 🚀 Getting started

### Prerequisites

- JDK 21
- Maven (or the included `mvnw`)
- PostgreSQL running on `localhost:5432`
- Node.js 18+ (for the frontend)

### 1. Create the databases

```sql
CREATE DATABASE liguemanagement;
CREATE DATABASE "equipeManagement";
CREATE DATABASE "JoueurManagement";
CREATE DATABASE "MatchManagement";
CREATE DATABASE "SanctionManagement";
```

Then set your own PostgreSQL username and password in each service's `application.properties`.

### 2. Start the backend **in this order**

```bash
# 1. Service registry (Eureka dashboard: http://localhost:8765)
cd ServiceRegistry/ServiceRegistry && ./mvnw spring-boot:run

# 2. Business services (any order, each in its own terminal)
cd leagueservice/leagueservice           && ./mvnw spring-boot:run
cd equipeservice/equipeservice           && ./mvnw spring-boot:run
cd joueurmanagement/joueurmanagement     && ./mvnw spring-boot:run
cd matchmanagement/matchmanagement       && ./mvnw spring-boot:run
cd sanctionmanagement/sanctionmanagement && ./mvnw spring-boot:run

# 3. API gateway
cd apiGateway/apiGateway && ./mvnw spring-boot:run
```

### 3. Start the frontend

```bash
cd frontend
npm install
npm run dev
```

Open **http://localhost:5173**.

Gateway on another host or port? Point the proxy at it:

```bash
VITE_GATEWAY=http://my-host:9990 npm run dev
```

### Troubleshooting

| Symptom | Fix |
|---|---|
| Banner: *"Aucun service ne répond"* | Start ServiceRegistry (8765), the 5 services, then apiGateway (9990) |
| Banner: *"Service indisponible : Joueurs"* | That service hasn't registered in Eureka yet. Check http://localhost:8765 and hit *Réessayer* |
| CORS errors in production | The Vite proxy only exists in dev. If you serve the built app from another origin, add `@CrossOrigin` to the controllers (only `Joueur` and `Match` have it today, `Sanction` allows only `127.0.0.1:5500`, `Ligue` and `Équipe` have none) or configure CORS once in the gateway |

### Build for production

```bash
npm run build     # outputs to frontend/dist
npm run preview   # serve the build locally
```

---

## 🗺 Roadmap

- [ ] Automatic suspension in the Joueur/Sanction services when a card threshold is crossed
- [ ] Authentication and role-based access (federation, club, public) with Spring Security + JWT
- [ ] "At risk" panel on the dashboard (4+ yellow cards or a red card)
- [ ] Decrement suspension duration after each match played
- [ ] Docker Compose for one-command startup
- [ ] Gateway-level CORS so the built frontend can be hosted anywhere

---

## 👥 Authors

<table>
  <tr>
    <td align="center"><b>Yassine Bouchoucha</b></td>
    <td align="center"><b>Ahmed Khalil Aloui</b></td>
  </tr>
</table>

Developed as a microservices project (DSI).

<div align="center">

⭐ *If you find this project useful, give it a star!* ⭐

</div>
