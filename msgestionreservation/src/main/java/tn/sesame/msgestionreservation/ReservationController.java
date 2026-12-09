package tn.sesame.msgestionreservation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation .*;

import java.time.LocalDate;
@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {
    private final ReservationService reservationService;

    @PostMapping
    public Reservation createReservation(
            @RequestParam Long studentId,
            @RequestParam String yearUniv,
            @RequestParam String startDate,
            @RequestParam String endDate) {

        return reservationService.createReservation(
                studentId,
                yearUniv,
                LocalDate.parse(startDate),
                LocalDate.parse(endDate)
        );
    }
}