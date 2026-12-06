package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Projet;

import java.util.List;

public record EquipeDTO(
        long id,
        String nom,
        String specialite,
        EntrepriseDTO entreprise,
        List<Projet> projets
) {
}
