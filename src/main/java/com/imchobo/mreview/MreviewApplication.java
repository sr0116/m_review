package com.imchobo.mreview;

import lombok.extern.log4j.Log4j2;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Log4j2
@SpringBootApplication
@EnableJpaAuditing
public class MreviewApplication {

  public static void main(String[] args) {
    SpringApplication.run(MreviewApplication.class, args);
    log.info("어플리케이션 실행");
  }

}
