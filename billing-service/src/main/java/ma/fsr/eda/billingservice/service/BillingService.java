package ma.fsr.eda.billingservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.fsr.eda.billingservice.event.dto.ConsultationCreatedEvent;
import ma.fsr.eda.billingservice.event.producer.BillingEventProducer;
import ma.fsr.eda.billingservice.model.Facture;
import ma.fsr.eda.billingservice.repository.FactureRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BillingService {

    private final FactureRepository repository;
    private final BillingEventProducer eventProducer;

    @Transactional
    public void generateFacture(ConsultationCreatedEvent event) {
        try {
            log.info("Generating facture for consultation: {}", event.getConsultationId());

            Facture facture = new Facture();
            facture.setConsultationId(event.getConsultationId());
            facture.setPatientId(event.getPatientId());
            facture.setMontant(200.0); // Montant fixe exemple
            facture.setStatut("CREATED");
            facture.setDateCreation(LocalDateTime.now());

            Facture saved = repository.save(facture);
            log.info("Facture created with id: {}", saved.getId());

            eventProducer.publishFactureCreated(saved);

        } catch (Exception e) {
            log.error("Error generating facture for consultation: {}", event.getConsultationId(), e);
            eventProducer.publishFactureFailed(
                    event.getConsultationId(),
                    "Erreur génération facture: " + e.getMessage()
            );
        }
    }

    public List<Facture> getAll() {
        return repository.findAll();
    }

    public Facture getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Facture introuvable : id = " + id));
    }
}
