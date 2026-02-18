package org.apache.maven.jar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.RequestParam;


@SpringBootApplication
@RestController
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}
    @GetMapping("/greet")
	public String rootendpoint() {
		return "Welcome to Spring Boot!";
	}
	
	 @GetMapping("/greet/{name}")
    public String greetWithName(@PathVariable String name) {
        return "Hello " + name + "! Welcome to Spring Boot!";
    }
	
@GetMapping("/greet/{name}/custom")
public String greetWithCustomMessage(
        @PathVariable String name,
        @RequestParam(required = false) String message) {

    if (message != null && !message.isEmpty()) {
        return "Hello " + name + "! " + message;
    }

    return "Hello " + name + "! Welcome to Spring Boot!";
}


}
