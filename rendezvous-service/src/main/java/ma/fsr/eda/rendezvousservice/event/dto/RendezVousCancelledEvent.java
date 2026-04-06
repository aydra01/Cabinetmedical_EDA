package ma.fsr.eda.rendezvousservice.event.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.fsr.eda.rendezvousservice.model.StatutRdv;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RendezVousCancelledEvent {
    private String eventId;
    private Long rendezVousId;
    private Long patientId;
    private Long medecinId;
    private String reason;
    private LocalDateTime dateCancellation;
}
