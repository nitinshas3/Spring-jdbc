package com.example.SBDB;

import com.example.SBDB.model.Alien;
import com.example.SBDB.repository.Alienrepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SbdbApplication {


	public static void main(String[] args) {


		ApplicationContext context = 	SpringApplication.run(SbdbApplication.class, args);
		Alien alien = context.getBean(Alien.class);
		alien.setId(111);
		alien.setName("Nitin");
		alien.setTech("cs");

		Alienrepo alienrepo = context.getBean(Alienrepo.class);
		alienrepo.save(alien);

		System.out.println(alienrepo.findAll());

	}


}
