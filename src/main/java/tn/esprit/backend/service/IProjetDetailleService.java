package tn.esprit.backend.service;

import tn.esprit.backend.dto.PrjDetailDTO;

import java.util.List;

public interface IProjetDetailleService {
    PrjDetailDTO addProjetDetaille(PrjDetailDTO projetDetaille);
    PrjDetailDTO updateProjetDetaille(PrjDetailDTO projetDetaille);
    void deleteProjetDetaille(Long id);
    PrjDetailDTO getProjetDetailleById(Long id);
    List<PrjDetailDTO> getAllProjetsDetailles();
    List<PrjDetailDTO> getProjetDetaillesByProjet(Long projetId);
    PrjDetailDTO assignProjetDetailleToProjet(Long projetDetailleId, Long projetId);
}
