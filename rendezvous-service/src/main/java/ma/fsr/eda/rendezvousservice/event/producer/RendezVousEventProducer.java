package ma.fsr.eda.rendezvousservice.event.producer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.fsr.eda.rendezvousservice.event.dto.RendezVousCancelledEvent;
import ma.fsr.eda.rendezvousservice.event.dto.RendezVousCreatedEvent;
import ma.fsr.eda.rendezvousservice.event.dto.RendezVousFailedEvent;
import ma.fsr.eda.rendezvousservice.model.RendezVous;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class RendezVousEventProducer {

    private final KafkaTemplate<String, Object> createdKafkaTemplate;

    public void publishRendezVousCreated(RendezVous rdv) {
        RendezVousCreatedEvent event = new RendezVousCreatedEvent(
                UUID.randomUUID().toString(),
                rdv.getId(),
                rdv.getPatientId(),
                rdv.getMedecinId(),
                rdv.getDateRdv(),
                rdv.getStatut(),
                rdv.getDateCreation()
        );
        log.info("Création du rendez-vous {}", rdv);
        createdKafkaTemplate.send("rendezvous.created", event.getEventId(), event);
    }

    public void publishRendezVousCreationFailed(String error, RendezVous rdv) {
        RendezVousFailedEvent event = new RendezVousFailedEvent(
                UUID.randomUUID().toString(),
                error,
                rdv
        );
        log.info("Erreur {} pour le rendez-vous {}", error, rdv);
        createdKafkaTemplate.send("rendezvous.failed", event.getEventId(), event);
    }

    public void publishRendezVousCancelled(RendezVous rdv) {
        RendezVousCancelledEvent event = new RendezVousCancelledEvent(
                UUID.randomUUID().toString(),
                rdv.getId(),
                rdv.getPatientId(),
                rdv.getMedecinId(),
                "Annulé suite à l'échec de facturation",
                LocalDateTime.now()
        );
        log.warn("SAGA: Publication de rendezvous.cancelled pour le RDV {}", rdv.getId());
        createdKafkaTemplate.send("rendezvous.cancelled", event.getEventId(), event);
    }
}