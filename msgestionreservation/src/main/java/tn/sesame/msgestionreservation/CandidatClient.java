package tn.sesame.msgestionreservation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
//spring.application.name=ms-student-service
@FeignClient(name = "candidat-service")
public interface CandidatClient {
    @GetMapping("/candidats/{idclient}")
    Candidat getCandidatById(@PathVariable("idclient") Long idclient);
}