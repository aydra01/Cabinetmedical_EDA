package ma.fsr.eda.billingservice.web;

import lombok.RequiredArgsConstructor;
import ma.fsr.eda.billingservice.model.Facture;
import ma.fsr.eda.billingservice.service.BillingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/internal/api/v1/factures")
@RequiredArgsConstructor
public class FactureController {

    private final BillingService billingService;

    @GetMapping
    public List<Facture> list() {
        return billingService.getAll();
    }

    @GetMapping("/{id}")
    public Facture getById(@PathVariable Long id) {
        return billingService.getById(id);
    }
}
