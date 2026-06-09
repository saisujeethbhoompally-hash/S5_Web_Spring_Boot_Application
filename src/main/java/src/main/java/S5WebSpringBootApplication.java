package src.main.java;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class S5WebSpringBootApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext cac=SpringApplication.run(S5WebSpringBootApplication.class, args);
		System.out.println(cac.getClass().getName()+" is the default implementation class for spring-boot-started-web application"
				+cac.getBeanDefinitionCount()+" is the total number of predefined classes loaded");
	}

}

