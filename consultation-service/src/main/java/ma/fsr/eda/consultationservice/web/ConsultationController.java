package ma.fsr.eda.consultationservice.web;

import lombok.RequiredArgsConstructor;
import ma.fsr.eda.consultationservice.model.Consultation;
import ma.fsr.eda.consultationservice.service.ConsultationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/internal/api/v1/consultations")
@RequiredArgsConstructor
public class ConsultationController {

    private final ConsultationService consultationService;

    @GetMapping
    public List<Consultation> list() {
        return consultationService.getAll();
    }

    @GetMapping("/{id}")
    public Consultation getById(@PathVariable Long id) {
        return consultationService.getById(id);
    }

    @GetMapping("/rendezvous/{rendezVousId}")
    public List<Consultation> getByRendezVous(@PathVariable Long rendezVousId) {
        return consultationService.getByRendezVousId(rendezVousId);
    }
}
