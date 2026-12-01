# Front – Gestion de ligues

React + Vite. Consomme l'API Gateway (`http://localhost:9990`) : `/api1` ligues, `/api2` équipes, `/api3` joueurs, `/api4` matchs, `/api5` sanctions.

## Lancer
1. Démarrer PostgreSQL, ServiceRegistry (8765), les 5 services, puis apiGateway (9990).
2. Dans ce dossier :
   ```
   npm install
   npm run dev
   ```
   Ouvrir http://localhost:5173. Le proxy Vite évite tout souci de CORS en développement.
3. Autre adresse de gateway : `VITE_GATEWAY=http://hote:port npm run dev`.

## CORS (déploiement)
Seuls `JoueurController` et `MatchController` ont `@CrossOrigin(origins = "*")`. `SanctionController` n'autorise que `http://127.0.0.1:5500`, et `LigueController` / `EquipeController` n'ont rien. Si le front est servi depuis une autre origine que la gateway, ajoutez `@CrossOrigin` sur ces trois contrôleurs (ou configurez le CORS dans la gateway).
