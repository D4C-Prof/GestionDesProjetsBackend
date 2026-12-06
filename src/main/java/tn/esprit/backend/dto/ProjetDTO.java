package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.ProjetDetaille;

import java.util.List;


public record ProjetDTO(
        Long id,
        String sujet,
        List<Equipe> equipes,
        List<ProjetDetaille> projetDetailles
) {}
