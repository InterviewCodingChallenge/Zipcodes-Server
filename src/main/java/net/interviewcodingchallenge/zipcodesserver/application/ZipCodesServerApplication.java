package net.interviewcodingchallenge.zipcodesserver.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan("net.interviewcodingchallenge.zipcodesserver")
@EntityScan("net.interviewcodingchallenge.zipcodesserver.models")
@EnableJpaRepositories("net.interviewcodingchallenge.zipcodesserver.repositories")
public class ZipCodesServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ZipCodesServerApplication.class, args);
	}

}
