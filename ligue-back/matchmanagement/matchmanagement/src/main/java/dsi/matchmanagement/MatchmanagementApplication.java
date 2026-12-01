package dsi.matchmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class MatchmanagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(MatchmanagementApplication.class, args);
	}

}
