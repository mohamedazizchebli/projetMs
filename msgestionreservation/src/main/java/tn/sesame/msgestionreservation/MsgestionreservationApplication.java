package tn.sesame.msgestionreservation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MsgestionreservationApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsgestionreservationApplication.class, args);
    }

}