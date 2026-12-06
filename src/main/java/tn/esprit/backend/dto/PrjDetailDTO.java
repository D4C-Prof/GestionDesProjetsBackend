package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Projet;

import java.time.LocalDate;

public record PrjDetailDTO(
        Long id,
        String description,
        String technologie,
        Double coutProvisoire,
        LocalDate dateDebut,
        Projet projet
) {
}
