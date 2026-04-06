package ma.fsr.eda.billingservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "factures")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Facture {

    @Id
    @GeneratedValue
    private Long id;

    private Long consultationId;
    private Long patientId;
    private Double montant;
    private String statut; // CREATED, FAILED
    private LocalDateTime dateCreation;
}
