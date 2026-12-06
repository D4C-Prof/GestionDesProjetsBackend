package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.dto.IMapper;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    private IMapper map;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @InjectMocks
    private EntrepriseServiceImpl entrepriseService;

    @Test
    void addEntreprise_returnsSavedDto() {
        Entreprise entity = Entreprise.builder().id(1L).nom("Esprit").address("Tunis").build();
        EntrepriseDTO dto = new EntrepriseDTO(1L, "Esprit", "Tunis", List.of());

        when(map.toEntity(dto)).thenReturn(entity);
        when(entrepriseRepository.save(entity)).thenReturn(entity);
        when(map.toDTO(entity)).thenReturn(dto);

        EntrepriseDTO result = entrepriseService.addEntreprise(dto);

        assertEquals(dto, result);
        verify(entrepriseRepository).save(entity);
    }

    @Test
    void updateEntreprise_returnsUpdatedDto() {
        Entreprise entity = Entreprise.builder().id(1L).nom("EspritUpdated").address("Ariana").build();
        EntrepriseDTO dto = new EntrepriseDTO(1L, "EspritUpdated", "Ariana", List.of());

        when(map.toEntity(dto)).thenReturn(entity);
        when(entrepriseRepository.save(entity)).thenReturn(entity);
        when(map.toDTO(entity)).thenReturn(dto);

        EntrepriseDTO result = entrepriseService.updateEntreprise(dto);

        assertEquals(dto, result);
        verify(entrepriseRepository).save(entity);
    }

    @Test
    void deleteEntreprise_callsDeleteById() {
        entrepriseService.deleteEntreprise(1L);
        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void getEntrepriseById_whenFound_returnsDto() {
        Entreprise entity = Entreprise.builder().id(1L).nom("Esprit").address("Tunis").build();
        EntrepriseDTO dto = new EntrepriseDTO(1L, "Esprit", "Tunis", List.of());

        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(map.toDTO(entity)).thenReturn(dto);

        EntrepriseDTO result = entrepriseService.getEntrepriseById(1L);

        assertEquals(dto, result);
    }

    @Test
    void getEntrepriseById_whenMissing_returnsNull() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());
        when(map.toDTO((Entreprise) null)).thenReturn(null);

        assertNull(entrepriseService.getEntrepriseById(99L));
    }

    @Test
    void getAllEntreprises_returnsDtoList() {
        Entreprise entity = Entreprise.builder().id(1L).nom("Esprit").address("Tunis").build();
        EntrepriseDTO dto = new EntrepriseDTO(1L, "Esprit", "Tunis", List.of());

        when(entrepriseRepository.findAll()).thenReturn(List.of(entity));
        when(map.eToDTOList(List.of(entity))).thenReturn(List.of(dto));

        List<EntrepriseDTO> result = entrepriseService.getAllEntreprises();

        assertEquals(List.of(dto), result);
    }
}
