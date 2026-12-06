package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.backend.dto.IMapper;
import tn.esprit.backend.dto.PrjDetailDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@Service
@AllArgsConstructor
public class ProjetDetailleServiceImpl implements IProjetDetailleService {

    ProjetDetailleRepository projetDetailleRepository;
    ProjetRepository projetRepository;
    IMapper map;

    @Override
    public PrjDetailDTO addProjetDetaille(PrjDetailDTO projetDetaille) {
        return map.toDTO(projetDetailleRepository.save(map.toEntity(projetDetaille)));
    }

    @Override
    public PrjDetailDTO updateProjetDetaille(PrjDetailDTO projetDetaille) {
        return map.toDTO(projetDetailleRepository.save(map.toEntity(projetDetaille)));
    }

    @Override
    public void deleteProjetDetaille(Long id) {
        projetDetailleRepository.deleteById(id);
    }

    @Override
    public PrjDetailDTO getProjetDetailleById(Long id) {
        return map.toDTO(projetDetailleRepository.findById(id).orElse(null));
    }

    @Override
    public List<PrjDetailDTO> getAllProjetsDetailles() {
        return map.pdToDTOList(projetDetailleRepository.findAll());
    }

    @Override
    public List<PrjDetailDTO> getProjetDetaillesByProjet(Long projetId) {
        return map.pdToDTOList(projetDetailleRepository.findByProjetId(projetId));
    }

    @Override
    public PrjDetailDTO assignProjetDetailleToProjet(Long projetDetailleId, Long projetId) {
        ProjetDetaille projetDetaille = projetDetailleRepository.findById(projetDetailleId).orElse(null);
        Projet projet = projetRepository.findById(projetId).orElse(null);
        assert projetDetaille != null;
        projetDetaille.setProjet(projet);
        return map.toDTO(projetDetailleRepository.save(projetDetaille));
    }
}
