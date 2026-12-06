package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.backend.dto.IMapper;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProjetController.class)
class ProjetControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private IProjetService projetService;

    @MockitoBean
    private IMapper map;

    @Test
    void addProjet_returnsSavedDto() throws Exception {
        Projet entity = Projet.builder().id(1L).sujet("CI/CD").build();
        ProjetDTO dto = new ProjetDTO(1L, "CI/CD", List.of(), List.of());

        when(map.toEntity(any(ProjetDTO.class))).thenReturn(entity);
        when(projetService.addProjet(entity)).thenReturn(entity);
        when(map.toDTO(entity)).thenReturn(dto);

        mockMvc.perform(post("/projet/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"id":1,"sujet":"CI/CD","equipes":[],"projetDetailles":[]}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.sujet").value("CI/CD"));
    }

    @Test
    void updateProjet_returnsUpdatedDto() throws Exception {
        Projet entity = Projet.builder().id(1L).sujet("CI/CD v2").build();
        ProjetDTO dto = new ProjetDTO(1L, "CI/CD v2", List.of(), List.of());

        when(map.toEntity(any(ProjetDTO.class))).thenReturn(entity);
        when(projetService.updateProjet(entity)).thenReturn(entity);
        when(map.toDTO(entity)).thenReturn(dto);

        mockMvc.perform(put("/projet/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"id":1,"sujet":"CI/CD v2","equipes":[],"projetDetailles":[]}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.sujet").value("CI/CD v2"));
    }

    @Test
    void deleteProjet_callsService() throws Exception {
        mockMvc.perform(delete("/projet/delete/1"))
                .andExpect(status().isOk());

        verify(projetService).deleteProjet(1L);
    }

    @Test
    void getProjetById_returnsDto() throws Exception {
        Projet entity = Projet.builder().id(1L).sujet("CI/CD").build();
        ProjetDTO dto = new ProjetDTO(1L, "CI/CD", List.of(), List.of());

        when(projetService.getProjetById(1L)).thenReturn(entity);
        when(map.toDTO(entity)).thenReturn(dto);

        mockMvc.perform(get("/projet/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void getAllProjets_returnsDtoList() throws Exception {
        Projet entity = Projet.builder().id(1L).sujet("CI/CD").build();
        ProjetDTO dto = new ProjetDTO(1L, "CI/CD", List.of(), List.of());

        when(projetService.getAllProjets()).thenReturn(List.of(entity));
        when(map.pToDTOList(List.of(entity))).thenReturn(List.of(dto));

        mockMvc.perform(get("/projet/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].sujet").value("CI/CD"));
    }
}
