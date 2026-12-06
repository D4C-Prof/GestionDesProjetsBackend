package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.dto.IMapper;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @Mock
    private IMapper map;

    @InjectMocks
    private EquipeServiceImpl equipeService;

    @Test
    void addEquipe_returnsSavedDto() {
        Equipe entity = Equipe.builder().id(1L).nom("DevOps").specialite("Cloud").build();
        EquipeDTO dto = new EquipeDTO(1L, "DevOps", "Cloud", null, List.of());

        when(map.toEntity(dto)).thenReturn(entity);
        when(equipeRepository.save(entity)).thenReturn(entity);
        when(map.toDTO(entity)).thenReturn(dto);

        assertEquals(dto, equipeService.addEquipe(dto));
    }

    @Test
    void updateEquipe_returnsUpdatedDto() {
        Equipe entity = Equipe.builder().id(1L).nom("DevOps2").specialite("CI/CD").build();
        EquipeDTO dto = new EquipeDTO(1L, "DevOps2", "CI/CD", null, List.of());

        when(map.toEntity(dto)).thenReturn(entity);
        when(equipeRepository.save(entity)).thenReturn(entity);
        when(map.toDTO(entity)).thenReturn(dto);

        assertEquals(dto, equipeService.updateEquipe(dto));
    }

    @Test
    void deleteEquipe_callsDeleteById() {
        equipeService.deleteEquipe(2L);
        verify(equipeRepository).deleteById(2L);
    }

    @Test
    void getEquipeById_whenFound_returnsDto() {
        Equipe entity = Equipe.builder().id(1L).nom("DevOps").specialite("Cloud").build();
        EquipeDTO dto = new EquipeDTO(1L, "DevOps", "Cloud", null, List.of());

        when(equipeRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(map.toDTO(entity)).thenReturn(dto);

        assertEquals(dto, equipeService.getEquipeById(1L));
    }

    @Test
    void getAllEquipes_returnsDtoList() {
        Equipe entity = Equipe.builder().id(1L).nom("DevOps").specialite("Cloud").build();
        EquipeDTO dto = new EquipeDTO(1L, "DevOps", "Cloud", null, List.of());

        when(equipeRepository.findAll()).thenReturn(List.of(entity));
        when(map.eqToDTOList(List.of(entity))).thenReturn(List.of(dto));

        assertEquals(List.of(dto), equipeService.getAllEquipes());
    }

    @Test
    void getEquipesByEntreprise_returnsFilteredDtoList() {
        Equipe entity = Equipe.builder().id(1L).nom("DevOps").specialite("Cloud").build();
        EquipeDTO dto = new EquipeDTO(1L, "DevOps", "Cloud", null, List.of());

        when(equipeRepository.findByEntrepriseId(10L)).thenReturn(List.of(entity));
        when(map.eqToDTOList(List.of(entity))).thenReturn(List.of(dto));

        assertEquals(List.of(dto), equipeService.getEquipesByEntreprise(10L));
    }

    @Test
    void assignEquipeToEntreprise_assignsAndSaves() {
        Equipe equipe = Equipe.builder().id(1L).nom("DevOps").build();
        Entreprise entreprise = Entreprise.builder().id(10L).nom("Esprit").build();
        EquipeDTO dto = new EquipeDTO(1L, "DevOps", null, null, List.of());

        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(10L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);
        when(map.toDTO(equipe)).thenReturn(dto);

        EquipeDTO result = equipeService.assignEquipeToEntreprise(1L, 10L);

        assertEquals(dto, result);
        assertEquals(entreprise, equipe.getEntreprise());
    }

    @Test
    void assignEquipeToEntreprise_whenEquipeMissing_throws() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());
        when(entrepriseRepository.findById(10L)).thenReturn(Optional.empty());

        assertThrows(Throwable.class, () -> equipeService.assignEquipeToEntreprise(99L, 10L));
    }

    @Test
    void assignEquipeToProjet_assignsAndSaves() {
        Equipe equipe = Equipe.builder().id(1L).nom("DevOps").projets(new ArrayList<>()).build();
        Projet projet = Projet.builder().id(5L).sujet("Sonar").build();
        EquipeDTO dto = new EquipeDTO(1L, "DevOps", null, null, List.of(projet));

        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(5L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);
        when(map.toDTO(equipe)).thenReturn(dto);

        EquipeDTO result = equipeService.assignEquipeToProjet(1L, 5L);

        assertEquals(dto, result);
        assertTrue(equipe.getProjets().contains(projet));
    }

    @Test
    void assignEquipeToProjet_whenEquipeMissing_throws() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());
        when(projetRepository.findById(5L)).thenReturn(Optional.empty());

        assertThrows(Throwable.class, () -> equipeService.assignEquipeToProjet(99L, 5L));
    }
}
