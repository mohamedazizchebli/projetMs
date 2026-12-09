package tn.sesame.msgestionreservation;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class Candidat {
    Long idCandidat;
    String nomCandidat;
    String prenomCandidat;
    String nicCandidat;
}