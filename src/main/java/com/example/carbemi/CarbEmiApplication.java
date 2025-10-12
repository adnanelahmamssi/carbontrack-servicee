package com.example.carbemi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
  @EnableFeignClients(basePackages = "com.example.carbemi.client")
@EnableScheduling
public class CarbEmiApplication {

  public static void main(String[] args) {
    SpringApplication.run(CarbEmiApplication.class, args);
  }
}
