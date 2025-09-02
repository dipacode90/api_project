package com.practice.skill;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootApplication(scanBasePackages = "com.practice.skill")
public class SkillApplicationTests {

	public static void main(String[] args){
		SpringApplication.run(SkillApplicationTests.class, args);
		System.out.println("Dipa Hello");
	}

}
