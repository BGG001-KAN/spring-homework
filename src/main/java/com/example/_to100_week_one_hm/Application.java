package com.example._to100_week_one_hm;

import com.example._to100_week_one_hm.Bakery.CakeBaker;
import com.example._to100_week_one_hm.Flavor.Chocolate;
import com.example._to100_week_one_hm.Flavor.Strawberry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application implements CommandLineRunner {

	final CakeBaker cakeBaker;

   public Application(CakeBaker cakeBaker){
	   this.cakeBaker=cakeBaker;
   }

	public static void main(String[] args) {

		SpringApplication.run(Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
        cakeBaker.bakeCake();
	}
}
