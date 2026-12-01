package dsi.equipeservice;

import dsi.equipeservice.repositories.EquipeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.web.bind.annotation.CrossOrigin;

@EnableDiscoveryClient
@SpringBootApplication
public class EquipeserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EquipeserviceApplication.class, args);


	

	}

}
