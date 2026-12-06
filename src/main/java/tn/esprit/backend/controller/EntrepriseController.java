package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@RestController
@RequestMapping("/entreprise")
@AllArgsConstructor
@CrossOrigin("*")
public class EntrepriseController {

    IEntrepriseService entrepriseService;

    @PostMapping("/add")
    public EntrepriseDTO addEntreprise(@RequestBody EntrepriseDTO entreprise) {
        return entrepriseService.addEntreprise(entreprise);
    }

    @PutMapping("/update")
    public EntrepriseDTO updateEntreprise(@RequestBody EntrepriseDTO entreprise) {
        return entrepriseService.updateEntreprise(entreprise);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEntreprise(@PathVariable Long id) {
        entrepriseService.deleteEntreprise(id);
    }

    @GetMapping("/get/{id}")
    public EntrepriseDTO getEntrepriseById(@PathVariable Long id) {
        return entrepriseService.getEntrepriseById(id);
    }

    @GetMapping("/all")
    public List<EntrepriseDTO> getAllEntreprises() {
        return entrepriseService.getAllEntreprises();
    }
}
