package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl projetService;

    @Test
    void addProjet_returnsSavedProjet() {
        Projet projet = Projet.builder().id(1L).sujet("CI/CD").build();
        when(projetRepository.save(projet)).thenReturn(projet);

        assertEquals(projet, projetService.addProjet(projet));
        verify(projetRepository).save(projet);
    }

    @Test
    void updateProjet_returnsUpdatedProjet() {
        Projet projet = Projet.builder().id(1L).sujet("CI/CD v2").build();
        when(projetRepository.save(projet)).thenReturn(projet);

        assertEquals(projet, projetService.updateProjet(projet));
        verify(projetRepository).save(projet);
    }

    @Test
    void deleteProjet_callsDeleteById() {
        projetService.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getProjetById_whenFound_returnsProjet() {
        Projet projet = Projet.builder().id(1L).sujet("CI/CD").build();
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));

        assertEquals(projet, projetService.getProjetById(1L));
    }

    @Test
    void getProjetById_whenMissing_returnsNull() {
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(projetService.getProjetById(99L));
    }

    @Test
    void getAllProjets_returnsAllProjets() {
        Projet projet = Projet.builder().id(1L).sujet("CI/CD").build();
        when(projetRepository.findAll()).thenReturn(List.of(projet));

        assertEquals(List.of(projet), projetService.getAllProjets());
    }
}
