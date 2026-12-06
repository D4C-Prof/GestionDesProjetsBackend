package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EntrepriseController.class)
class EntrepriseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private IEntrepriseService entrepriseService;

    @Test
    void addEntreprise_returnsSavedDto() throws Exception {
        EntrepriseDTO dto = new EntrepriseDTO(1L, "Esprit", "Tunis", List.of());
        when(entrepriseService.addEntreprise(any(EntrepriseDTO.class))).thenReturn(dto);

        mockMvc.perform(post("/entreprise/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"id":1,"nom":"Esprit","address":"Tunis","equipes":[]}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nom").value("Esprit"));
    }

    @Test
    void updateEntreprise_returnsUpdatedDto() throws Exception {
        EntrepriseDTO dto = new EntrepriseDTO(1L, "Esprit2", "Ariana", List.of());
        when(entrepriseService.updateEntreprise(any(EntrepriseDTO.class))).thenReturn(dto);

        mockMvc.perform(put("/entreprise/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"id":1,"nom":"Esprit2","address":"Ariana","equipes":[]}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("Esprit2"));
    }

    @Test
    void deleteEntreprise_callsService() throws Exception {
        mockMvc.perform(delete("/entreprise/delete/1"))
                .andExpect(status().isOk());

        verify(entrepriseService).deleteEntreprise(1L);
    }

    @Test
    void getEntrepriseById_returnsDto() throws Exception {
        EntrepriseDTO dto = new EntrepriseDTO(1L, "Esprit", "Tunis", List.of());
        when(entrepriseService.getEntrepriseById(1L)).thenReturn(dto);

        mockMvc.perform(get("/entreprise/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.address").value("Tunis"));
    }

    @Test
    void getAllEntreprises_returnsList() throws Exception {
        EntrepriseDTO dto = new EntrepriseDTO(1L, "Esprit", "Tunis", List.of());
        when(entrepriseService.getAllEntreprises()).thenReturn(List.of(dto));

        mockMvc.perform(get("/entreprise/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1));
    }

    @Test
    void cors_allowsConfiguredOrigin_andRejectsUntrustedOrigin() throws Exception {
        when(entrepriseService.getAllEntreprises()).thenReturn(List.of());

        mockMvc.perform(get("/entreprise/all")
                        .header("Origin", "http://localhost:4200"))
                .andExpect(status().isOk())
                .andExpect(header().string("Access-Control-Allow-Origin", "http://localhost:4200"));

        mockMvc.perform(get("/entreprise/all")
                        .header("Origin", "https://evil.example"))
                .andExpect(status().isForbidden())
                .andExpect(header().doesNotExist("Access-Control-Allow-Origin"));
    }
}
