package ma.fsr.eda.consultationservice.event.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RendezVousCreatedEvent {
    private String eventId;
    private Long rendezVousId;
    private Long patientId;
    private Long medecinId;
    private LocalDateTime dateRendezVous;
    private String statut;
    private LocalDateTime dateCreation;
}
