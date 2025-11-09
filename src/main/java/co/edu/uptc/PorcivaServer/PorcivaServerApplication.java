package co.edu.uptc.PorcivaServer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;


@SpringBootApplication
@EnableEurekaServer
public class PorcivaServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(PorcivaServerApplication.class, args);
	}

}
