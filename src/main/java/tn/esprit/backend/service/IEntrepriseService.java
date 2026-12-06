package tn.esprit.backend.service;

import tn.esprit.backend.dto.EntrepriseDTO;

import java.util.List;

public interface IEntrepriseService {
    EntrepriseDTO addEntreprise(EntrepriseDTO entreprise);
    EntrepriseDTO updateEntreprise(EntrepriseDTO entreprise);
    void deleteEntreprise(Long id);
    EntrepriseDTO getEntrepriseById(Long id);
    List<EntrepriseDTO> getAllEntreprises();
}
