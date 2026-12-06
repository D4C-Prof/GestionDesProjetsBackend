package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EquipeController.class)
class EquipeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private IEquipeService equipeService;

    @Test
    void addEquipe_returnsSavedDto() throws Exception {
        EquipeDTO dto = new EquipeDTO(1L, "DevOps", "Cloud", null, List.of());
        when(equipeService.addEquipe(any(EquipeDTO.class))).thenReturn(dto);

        mockMvc.perform(post("/equipe/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"id":1,"nom":"DevOps","specialite":"Cloud","entreprise":null,"projets":[]}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("DevOps"));
    }

    @Test
    void updateEquipe_returnsUpdatedDto() throws Exception {
        EquipeDTO dto = new EquipeDTO(1L, "Platform", "K8s", null, List.of());
        when(equipeService.updateEquipe(any(EquipeDTO.class))).thenReturn(dto);

        mockMvc.perform(put("/equipe/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"id":1,"nom":"Platform","specialite":"K8s","entreprise":null,"projets":[]}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.specialite").value("K8s"));
    }

    @Test
    void deleteEquipe_callsService() throws Exception {
        mockMvc.perform(delete("/equipe/delete/2"))
                .andExpect(status().isOk());

        verify(equipeService).deleteEquipe(2L);
    }

    @Test
    void getEquipeById_returnsDto() throws Exception {
        EquipeDTO dto = new EquipeDTO(1L, "DevOps", "Cloud", null, List.of());
        when(equipeService.getEquipeById(1L)).thenReturn(dto);

        mockMvc.perform(get("/equipe/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void getAllEquipes_returnsList() throws Exception {
        EquipeDTO dto = new EquipeDTO(1L, "DevOps", "Cloud", null, List.of());
        when(equipeService.getAllEquipes()).thenReturn(List.of(dto));

        mockMvc.perform(get("/equipe/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nom").value("DevOps"));
    }

    @Test
    void getEquipesByEntreprise_returnsFilteredList() throws Exception {
        EquipeDTO dto = new EquipeDTO(1L, "DevOps", "Cloud", null, List.of());
        when(equipeService.getEquipesByEntreprise(10L)).thenReturn(List.of(dto));

        mockMvc.perform(get("/equipe/by-entreprise/10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1));
    }

    @Test
    void assignEquipeToEntreprise_returnsDto() throws Exception {
        EquipeDTO dto = new EquipeDTO(1L, "DevOps", "Cloud", null, List.of());
        when(equipeService.assignEquipeToEntreprise(1L, 10L)).thenReturn(dto);

        mockMvc.perform(put("/equipe/assign-entreprise/1/10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void assignEquipeToProjet_returnsDto() throws Exception {
        EquipeDTO dto = new EquipeDTO(1L, "DevOps", "Cloud", null, List.of());
        when(equipeService.assignEquipeToProjet(1L, 5L)).thenReturn(dto);

        mockMvc.perform(put("/equipe/assign-projet/1/5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }
}
