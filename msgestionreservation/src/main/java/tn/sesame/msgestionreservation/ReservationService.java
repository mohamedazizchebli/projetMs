package tn.sesame.msgestionreservation;
import java.time.LocalDate;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReservationService {
    private final CandidatClient studentClient;
    private final ReservationRepository reservationRepository;

    public Reservation createReservation(Long idcandidat, String yearUniv, LocalDate startDate, LocalDate endDate) {
        // 1. Vérifier que le candidat existe via Feign
        Candidat candidat;
        try {
            candidat = studentClient.getCandidatById(idcandidat);
        } catch (FeignException.NotFound e) {
            throw new CandidatNotFoundException(idcandidat);
        }
        System.out.println("candiat reçu du MS Candidats : " + candidat);

// 2. Créer la réservation
        Reservation res = new Reservation();
        res.setIdclient(idcandidat);
        res.setEndDate(endDate);
        res.setStartDate(startDate);
        res.setEstValide(true);

// 3. Sauvegarder
        return reservationRepository.save(res);
    }
}