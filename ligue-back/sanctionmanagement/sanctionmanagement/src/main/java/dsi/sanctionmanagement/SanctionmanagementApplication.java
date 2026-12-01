package dsi.sanctionmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class SanctionmanagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(SanctionmanagementApplication.class, args);
	}

}
