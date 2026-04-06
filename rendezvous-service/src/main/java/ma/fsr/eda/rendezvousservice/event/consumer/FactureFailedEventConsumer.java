package ma.fsr.eda.rendezvousservice.event.consumer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.fsr.eda.rendezvousservice.event.dto.FactureFailedEvent;
import ma.fsr.eda.rendezvousservice.service.RendezVousService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class FactureFailedEventConsumer {

    private final RendezVousService rendezVousService;

    @KafkaListener(topics = "facture.failed",
            containerFactory = "factureFailedKafkaListenerContainerFactory",
            groupId = "rendezvous-group")
    public void consume(FactureFailedEvent event) {
        log.warn("Received FactureFailedEvent - Saga compensation: consultationId={}, reason={}",
                event.getConsultationId(), event.getReason());
        rendezVousService.cancelRendezVousByConsultationFailure(event);
    }
}
