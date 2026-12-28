
package com.example.heluxe.controllertest;

import com.example.heluxe.controller.TreatmentController;
import com.example.heluxe.model.Treatment;
import com.example.heluxe.service.TreatmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TreatmentController.class)
class TreatmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TreatmentService treatmentService;

    @Test
    void shouldReturnTreatmentsAsJson() throws Exception {
        Treatment treatment = new Treatment();
        treatment.setName("Ansigtsbehandling");
        treatment.setDescription("Pleje og rens af huden");
        treatment.setPrice(new BigDecimal("599.00"));
        treatment.setDuration(60);

        when(treatmentService.getAllTreatments())
                .thenReturn(List.of(treatment));

        mockMvc.perform(get("/api/treatments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name")
                        .value("Ansigtsbehandling"))
                .andExpect(jsonPath("$[0].description")
                        .value("Pleje og rens af huden"))
                .andExpect(jsonPath("$[0].price")
                        .value(599.00))
                .andExpect(jsonPath("$[0].duration")
                        .value(60));
    }

    @Test
    void shouldReturnEmptyListWhenNoTreatmentsExist() throws Exception {
        when(treatmentService.getAllTreatments())
                .thenReturn(List.of());

        mockMvc.perform(get("/api/treatments"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }
    @Test
    void shouldReturnTreatmentById() throws Exception {
        Treatment treatment = new Treatment();
        treatment.setId(1L);
        treatment.setName("Ansigtsbehandling");
        treatment.setDescription("En afslappende ansigtsbehandling.");
        treatment.setDetailedDescription("En grundig ansigtsbehandling.");
        treatment.setPrice(new BigDecimal("599.00"));
        treatment.setDuration(60);

        when(treatmentService.getTreatmentById(1L))
                .thenReturn(Optional.of(treatment));

        mockMvc.perform(get("/api/treatments/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Ansigtsbehandling"))
                .andExpect(jsonPath("$.description")
                        .value("En afslappende ansigtsbehandling."))
                .andExpect(jsonPath("$.detailedDescription")
                        .value("En grundig ansigtsbehandling."))
                .andExpect(jsonPath("$.price").value(599.00))
                .andExpect(jsonPath("$.duration").value(60));
    }
    @Test
    void shouldReturn404WhenTreatmentDoesNotExist() throws Exception {
        when(treatmentService.getTreatmentById(999L))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/api/treatments/999"))
                .andExpect(status().isNotFound());
    }
}

