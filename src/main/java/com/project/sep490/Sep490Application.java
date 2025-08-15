package com.project.sep490;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "appAuditorAware")
public class Sep490Application {

  public static void main(String[] args) {
    SpringApplication.run(Sep490Application.class, args);
  }
}
