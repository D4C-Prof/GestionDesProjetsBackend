package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.backend.dto.PrjDetailDTO;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProjetDetailleController.class)
class ProjetDetailleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private IProjetDetailleService projetDetailleService;

    @Test
    void addProjetDetaille_returnsSavedDto() throws Exception {
        PrjDetailDTO dto = new PrjDetailDTO(1L, "Desc", "Spring", 1500.0, LocalDate.of(2026, 1, 1), null);
        when(projetDetailleService.addProjetDetaille(any(PrjDetailDTO.class))).thenReturn(dto);

        mockMvc.perform(post("/projet-detaille/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"id":1,"description":"Desc","technologie":"Spring","coutProvisoire":1500.0,"dateDebut":"2026-01-01","projet":null}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.technologie").value("Spring"));
    }

    @Test
    void updateProjetDetaille_returnsUpdatedDto() throws Exception {
        PrjDetailDTO dto = new PrjDetailDTO(1L, "Updated", "Java", 2000.0, null, null);
        when(projetDetailleService.updateProjetDetaille(any(PrjDetailDTO.class))).thenReturn(dto);

        mockMvc.perform(put("/projet-detaille/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"id":1,"description":"Updated","technologie":"Java","coutProvisoire":2000.0,"dateDebut":null,"projet":null}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.description").value("Updated"));
    }

    @Test
    void deleteProjetDetaille_callsService() throws Exception {
        mockMvc.perform(delete("/projet-detaille/delete/3"))
                .andExpect(status().isOk());

        verify(projetDetailleService).deleteProjetDetaille(3L);
    }

    @Test
    void getProjetDetailleById_returnsDto() throws Exception {
        PrjDetailDTO dto = new PrjDetailDTO(1L, "Desc", "Spring", 1500.0, null, null);
        when(projetDetailleService.getProjetDetailleById(1L)).thenReturn(dto);

        mockMvc.perform(get("/projet-detaille/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void getAllProjetsDetailles_returnsList() throws Exception {
        PrjDetailDTO dto = new PrjDetailDTO(1L, "Desc", "Spring", 1500.0, null, null);
        when(projetDetailleService.getAllProjetsDetailles()).thenReturn(List.of(dto));

        mockMvc.perform(get("/projet-detaille/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1));
    }

    @Test
    void getProjetDetaillesByProjet_returnsList() throws Exception {
        PrjDetailDTO dto = new PrjDetailDTO(1L, "Desc", "Spring", 1500.0, null, null);
        when(projetDetailleService.getProjetDetaillesByProjet(5L)).thenReturn(List.of(dto));

        mockMvc.perform(get("/projet-detaille/by-projet/5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1));
    }

    @Test
    void assignProjetDetailleToProjet_returnsDto() throws Exception {
        PrjDetailDTO dto = new PrjDetailDTO(1L, "Desc", "Spring", 1500.0, null, null);
        when(projetDetailleService.assignProjetDetailleToProjet(1L, 5L)).thenReturn(dto);

        mockMvc.perform(put("/projet-detaille/assign-projet/1/5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }
}
