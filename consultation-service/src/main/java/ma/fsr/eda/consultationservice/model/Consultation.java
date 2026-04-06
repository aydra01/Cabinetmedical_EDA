package ma.fsr.eda.consultationservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "consultations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Consultation {

    @Id
    @GeneratedValue
    private Long id;

    private Long rendezVousId;
    private Long patientId;
    private Long medecinId;
    private LocalDateTime dateConsultation;
    private String statut; // CREATED, COMPLETED
}
