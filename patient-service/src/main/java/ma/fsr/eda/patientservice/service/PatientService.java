package ma.fsr.eda.patientservice.service;


import ma.fsr.eda.patientservice.event.producer.PatientEventProducer;
import ma.fsr.eda.patientservice.model.Patient;
import ma.fsr.eda.patientservice.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientEventProducer eventProducer;

    public Patient create(Patient patient) throws Exception {
        if (patient.getNom() == null || patient.getNom().isBlank()) {
            throw new Exception("Le nom du patient est obligatoire.");
        }
        if (patient.getTelephone() == null || patient.getTelephone().isBlank()) {
            throw new Exception("Le téléphone du patient est obligatoire.");
        }
        if (patient.getDateNaissance().isAfter(LocalDate.now())) {
            throw new Exception("La date de naissance ne peut pas être future.");
        }

        patient.setDateCreation(LocalDateTime.now());
        Patient patientSaved = patientRepository.save(patient);

        eventProducer.publishPatientCreated(patientSaved);

        return patientSaved;
    }

    public Patient getPatient(Long id) throws Exception {
        return patientRepository.findById(id)
                .orElseThrow(() -> new Exception("Patient introuvable : id = " + id));
    }

    public List<Patient> list() {
        return patientRepository.findAll();
    }

    public Patient update(Long id, Patient updatedPatient) throws Exception {
        Patient existing = getPatient(id);
        if (updatedPatient.getNom() != null) existing.setNom(updatedPatient.getNom());
        if (updatedPatient.getEmail() != null) existing.setEmail(updatedPatient.getEmail());
        if (updatedPatient.getTelephone() != null) existing.setTelephone(updatedPatient.getTelephone());
        if (updatedPatient.getDateNaissance() != null) existing.setDateNaissance(updatedPatient.getDateNaissance());
        if (updatedPatient.getGenre() != null) existing.setGenre(updatedPatient.getGenre());
        return patientRepository.save(existing);
    }

    public void delete(Long id) throws Exception {
        Patient patient = getPatient(id);
        patientRepository.delete(patient);
    }
}
