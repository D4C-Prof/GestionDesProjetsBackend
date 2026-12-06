package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.dto.IMapper;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

@Service
@AllArgsConstructor
public class EquipeServiceImpl implements IEquipeService {

    EquipeRepository equipeRepository;
    EntrepriseRepository entrepriseRepository;
    ProjetRepository projetRepository;
    IMapper map;

    @Override
    public EquipeDTO addEquipe(EquipeDTO equipe) {
        return map.toDTO(equipeRepository.save(map.toEntity(equipe)));
    }

    @Override
    public EquipeDTO updateEquipe(EquipeDTO equipe) {
        return map.toDTO(equipeRepository.save(map.toEntity(equipe)));}

    @Override
    public void deleteEquipe(Long id) {
        equipeRepository.deleteById(id);
    }

    @Override
    public EquipeDTO getEquipeById(Long id) {
        return map.toDTO(equipeRepository.findById(id).orElse(null));
    }

    @Override
    public List<EquipeDTO> getAllEquipes() {
        return map.eqToDTOList(equipeRepository.findAll());
    }

    @Override
    public List<EquipeDTO> getEquipesByEntreprise(Long entrepriseId) {
        return map.eqToDTOList(equipeRepository.findByEntrepriseId(entrepriseId));
    }

    @Override
    public EquipeDTO assignEquipeToEntreprise(Long equipeId, Long entrepriseId) {
        Equipe equipe = equipeRepository.findById(equipeId).orElse(null);
        Entreprise entreprise = entrepriseRepository.findById(entrepriseId).orElse(null);
        assert equipe != null;
        equipe.setEntreprise(entreprise);
        return map.toDTO(equipeRepository.save(equipe));
    }

    @Override
    public EquipeDTO assignEquipeToProjet(Long equipeId, Long projetId) {
        Equipe equipe = equipeRepository.findById(equipeId).orElse(null);
        Projet projet = projetRepository.findById(projetId).orElse(null);
        assert equipe != null;
        equipe.getProjets().add(projet);
        return map.toDTO(equipeRepository.save(equipe));
    }
}
