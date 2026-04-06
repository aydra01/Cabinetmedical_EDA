package ma.fsr.eda.consultationservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.fsr.eda.consultationservice.event.dto.RendezVousCreatedEvent;
import ma.fsr.eda.consultationservice.event.producer.ConsultationEventProducer;
import ma.fsr.eda.consultationservice.model.Consultation;
import ma.fsr.eda.consultationservice.repository.ConsultationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ConsultationService {

    private final ConsultationRepository repository;
    private final ConsultationEventProducer eventProducer;

    @Transactional
    public void createConsultationFromRdv(RendezVousCreatedEvent event) {
        log.info("Creating consultation from RendezVous: {}", event.getRendezVousId());

        Consultation consultation = new Consultation();
        consultation.setRendezVousId(event.getRendezVousId());
        consultation.setPatientId(event.getPatientId());
        consultation.setMedecinId(event.getMedecinId());
        consultation.setDateConsultation(LocalDateTime.now());
        consultation.setStatut("CREATED");

        Consultation saved = repository.save(consultation);
        log.info("Consultation created with id: {}", saved.getId());

        eventProducer.publishConsultationCreated(saved);
    }

    public List<Consultation> getAll() {
        return repository.findAll();
    }

    public Consultation getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consultation introuvable : id = " + id));
    }

    public List<Consultation> getByRendezVousId(Long rendezVousId) {
        return repository.findByRendezVousId(rendezVousId);
    }
}
