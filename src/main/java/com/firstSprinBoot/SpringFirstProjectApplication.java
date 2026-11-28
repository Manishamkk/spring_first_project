package com.firstSprinBoot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@SpringBootApplication
public class SpringFirstProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringFirstProjectApplication.class, args);
	}
	@GetMapping("/hii")
	public String home() {
		return "hello manisha";
	}
	
}
