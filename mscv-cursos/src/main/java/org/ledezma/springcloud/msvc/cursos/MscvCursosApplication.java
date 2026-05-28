package org.ledezma.springcloud.msvc.cursos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MscvCursosApplication {

	public static void main(String[] args) {
		SpringApplication.run(MscvCursosApplication.class, args);
	}

}
