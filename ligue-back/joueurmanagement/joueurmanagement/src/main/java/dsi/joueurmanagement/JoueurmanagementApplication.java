package dsi.joueurmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class JoueurmanagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(JoueurmanagementApplication.class, args);
	}

}
