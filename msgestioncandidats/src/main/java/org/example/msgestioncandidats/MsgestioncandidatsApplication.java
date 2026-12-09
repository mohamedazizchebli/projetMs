
package org.example.msgestioncandidats;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.stream.Stream;

@SpringBootApplication
public class MsgestioncandidatsApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsgestioncandidatsApplication.class, args);
    }

    @Bean
    //la methode se lance à chaque fois le projet run
    ApplicationRunner start(CandidatRepo repo) {
        return args -> {
            Stream.of(
                    new Candidat("Rihab", "Idoudi", "Tunis"),
                    new Candidat("Ahmed", "Mrabet", "Tunis")
            ).forEach(candidat -> {
                repo.save(candidat);
            });
            repo.findAll().forEach(System.out::println);
        };
    }
}
