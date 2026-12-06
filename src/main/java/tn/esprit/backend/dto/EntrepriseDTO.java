package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Equipe;

import java.util.List;

public record EntrepriseDTO(
        long id,
        String nom,
        String address,
        List<Equipe> equipes
) {}
