package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.IMapper;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

@RestController
@RequestMapping("/projet")
@AllArgsConstructor
@CrossOrigin("*")
public class ProjetController {

    IProjetService projetService;
    IMapper map;

    @PostMapping("/add")
    public ProjetDTO addProjet(@RequestBody ProjetDTO projet) {
        return map.toDTO(projetService.addProjet(map.toEntity(projet)));
    }

    @PutMapping("/update")
    public ProjetDTO updateProjet(@RequestBody ProjetDTO projet) {
        return map.toDTO(projetService.updateProjet(map.toEntity(projet)));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjet(@PathVariable Long id) {
        projetService.deleteProjet(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDTO getProjetById(@PathVariable Long id) {
        return map.toDTO(projetService.getProjetById(id));
    }

    @GetMapping("/all")
    public List<ProjetDTO> getAllProjets() {
        return map.pToDTOList(projetService.getAllProjets());
    }
}
