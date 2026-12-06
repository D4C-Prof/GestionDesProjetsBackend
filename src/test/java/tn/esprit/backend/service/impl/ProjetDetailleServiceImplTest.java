package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.IMapper;
import tn.esprit.backend.dto.PrjDetailDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Mock
    private ProjetRepository projetRepository;

    @Mock
    private IMapper map;

    @InjectMocks
    private ProjetDetailleServiceImpl projetDetailleService;

    @Test
    void addProjetDetaille_returnsSavedDto() {
        ProjetDetaille entity = ProjetDetaille.builder().id(1L).description("Desc").technologie("Spring").coutProvisoire(1000.0).dateDebut(LocalDate.of(2026, 1, 1)).build();
        PrjDetailDTO dto = new PrjDetailDTO(1L, "Desc", "Spring", 1000.0, LocalDate.of(2026, 1, 1), null);

        when(map.toEntity(dto)).thenReturn(entity);
        when(projetDetailleRepository.save(entity)).thenReturn(entity);
        when(map.toDTO(entity)).thenReturn(dto);

        assertEquals(dto, projetDetailleService.addProjetDetaille(dto));
    }

    @Test
    void updateProjetDetaille_returnsUpdatedDto() {
        ProjetDetaille entity = ProjetDetaille.builder().id(1L).description("Updated").technologie("Java").coutProvisoire(2000.0).build();
        PrjDetailDTO dto = new PrjDetailDTO(1L, "Updated", "Java", 2000.0, null, null);

        when(map.toEntity(dto)).thenReturn(entity);
        when(projetDetailleRepository.save(entity)).thenReturn(entity);
        when(map.toDTO(entity)).thenReturn(dto);

        assertEquals(dto, projetDetailleService.updateProjetDetaille(dto));
    }

    @Test
    void deleteProjetDetaille_callsDeleteById() {
        projetDetailleService.deleteProjetDetaille(3L);
        verify(projetDetailleRepository).deleteById(3L);
    }

    @Test
    void getProjetDetailleById_whenFound_returnsDto() {
        ProjetDetaille entity = ProjetDetaille.builder().id(1L).description("Desc").build();
        PrjDetailDTO dto = new PrjDetailDTO(1L, "Desc", null, null, null, null);

        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(map.toDTO(entity)).thenReturn(dto);

        assertEquals(dto, projetDetailleService.getProjetDetailleById(1L));
    }

    @Test
    void getAllProjetsDetailles_returnsDtoList() {
        ProjetDetaille entity = ProjetDetaille.builder().id(1L).description("Desc").build();
        PrjDetailDTO dto = new PrjDetailDTO(1L, "Desc", null, null, null, null);

        when(projetDetailleRepository.findAll()).thenReturn(List.of(entity));
        when(map.pdToDTOList(List.of(entity))).thenReturn(List.of(dto));

        assertEquals(List.of(dto), projetDetailleService.getAllProjetsDetailles());
    }

    @Test
    void getProjetDetaillesByProjet_returnsFilteredDtoList() {
        ProjetDetaille entity = ProjetDetaille.builder().id(1L).description("Desc").build();
        PrjDetailDTO dto = new PrjDetailDTO(1L, "Desc", null, null, null, null);

        when(projetDetailleRepository.findByProjetId(5L)).thenReturn(List.of(entity));
        when(map.pdToDTOList(List.of(entity))).thenReturn(List.of(dto));

        assertEquals(List.of(dto), projetDetailleService.getProjetDetaillesByProjet(5L));
    }

    @Test
    void assignProjetDetailleToProjet_assignsAndSaves() {
        ProjetDetaille entity = ProjetDetaille.builder().id(1L).description("Desc").build();
        Projet projet = Projet.builder().id(5L).sujet("Sonar").build();
        PrjDetailDTO dto = new PrjDetailDTO(1L, "Desc", null, null, null, projet);

        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(projetRepository.findById(5L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(entity)).thenReturn(entity);
        when(map.toDTO(entity)).thenReturn(dto);

        PrjDetailDTO result = projetDetailleService.assignProjetDetailleToProjet(1L, 5L);

        assertEquals(dto, result);
        assertEquals(projet, entity.getProjet());
    }

    @Test
    void assignProjetDetailleToProjet_whenMissing_throws() {
        when(projetDetailleRepository.findById(99L)).thenReturn(Optional.empty());
        when(projetRepository.findById(5L)).thenReturn(Optional.empty());

        assertThrows(Throwable.class, () -> projetDetailleService.assignProjetDetailleToProjet(99L, 5L));
    }
}
