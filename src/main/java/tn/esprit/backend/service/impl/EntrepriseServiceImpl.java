package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.dto.IMapper;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@Service
@AllArgsConstructor
public class EntrepriseServiceImpl implements IEntrepriseService {

    IMapper map;
    EntrepriseRepository entrepriseRepository;

    @Override
    public EntrepriseDTO addEntreprise(EntrepriseDTO entreprise) {
        return map.toDTO(entrepriseRepository.save(map.toEntity(entreprise)));
    }

    @Override
    public EntrepriseDTO updateEntreprise(EntrepriseDTO entreprise) {
        return map.toDTO(entrepriseRepository.save(map.toEntity(entreprise)));
    }

    @Override
    public void deleteEntreprise(Long id) {
        entrepriseRepository.deleteById(id);
    }

    @Override
    public EntrepriseDTO getEntrepriseById(Long id) {
        return map.toDTO(entrepriseRepository.findById(id).orElse(null));
    }

    @Override
    public List<EntrepriseDTO> getAllEntreprises() {
        return map.eToDTOList(entrepriseRepository.findAll());
    }
}
