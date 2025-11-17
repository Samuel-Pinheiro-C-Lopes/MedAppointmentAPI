package io.github.samuel_pinheiro_c_lopes.medappointment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.web.config.EnableSpringDataWebSupport;

@SpringBootApplication
@EnableSpringDataWebSupport
public class MedappointmentApplication {

	public static void main(String[] args) {
		SpringApplication.run(MedappointmentApplication.class, args);
	}

}
