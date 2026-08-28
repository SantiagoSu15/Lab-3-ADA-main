package com.carbontracker.infrastructure.controller;

import com.carbontracker.application.CalculateTripEmissionsUseCase;
import com.carbontracker.infrastructure.exception.GlobalExceptionHandler;
import com.carbontracker.infrastructure.dto.CalculateTripRequestDto;
import com.carbontracker.infrastructure.mapper.TripMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TripController.class)
@Import(GlobalExceptionHandler.class)
class TripControllerIntegrationTest {

    // This use case is stateless, and Trip is immutable, so no concurrency-specific test is needed.
    // A synthetic concurrent stress test would add noise without validating any real shared-state risk.

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CalculateTripEmissionsUseCase calculateTripEmissionsUseCase;

    @MockBean
    private TripMapper tripMapper;

    @Test
    void shouldCalculateEmissionsSuccessfully() throws Exception {
        CalculateTripRequestDto request = new CalculateTripRequestDto(100.0, com.carbontracker.domain.VehicleType.GASOLINA);

        given(calculateTripEmissionsUseCase.calculate(anyDouble(), any())).willReturn(19.2);

        mockMvc.perform(post("/api/trips/calculate-emissions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.distanceKm").value(100.0))
                .andExpect(jsonPath("$.tipoVehiculo").value("GASOLINA"))
                .andExpect(jsonPath("$.emisionesKgCO2e").value(19.2));
    }

    @Test
    void shouldReturnBadRequestWhenDistanceIsMissing() throws Exception {
        String missingDistanceJson = "{\"tipoVehiculo\":\"GASOLINA\"}";

        mockMvc.perform(post("/api/trips/calculate-emissions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(missingDistanceJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.message").value(org.hamcrest.Matchers.containsString("distanceKm")))
                .andExpect(jsonPath("$.path").value("/api/trips/calculate-emissions"));
    }

    @Test
    void shouldReturnBadRequestWhenVehicleTypeIsMissing() throws Exception {
        String missingVehicleTypeJson = "{\"distanceKm\":100.0}";

        mockMvc.perform(post("/api/trips/calculate-emissions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(missingVehicleTypeJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.message").value(org.hamcrest.Matchers.containsString("tipoVehiculo")))
                .andExpect(jsonPath("$.path").value("/api/trips/calculate-emissions"));
    }

    @Test
    void shouldReturnBadRequestWhenVehicleTypeIsNotRecognized() throws Exception {
        String invalidVehicleTypeJson = "{\"distanceKm\":100.0,\"tipoVehiculo\":\"HIBRIDO\"}";

        mockMvc.perform(post("/api/trips/calculate-emissions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidVehicleTypeJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.message").exists())
                .andExpect(jsonPath("$.path").value("/api/trips/calculate-emissions"));
    }

    @Test
    void shouldReturnBadRequestWhenJsonIsMalformed() throws Exception {
        String malformedJson = "{\"distanceKm\":100.0,\"tipoVehiculo\":\"GASOLINA\"";

        mockMvc.perform(post("/api/trips/calculate-emissions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(malformedJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.message").exists())
                .andExpect(jsonPath("$.path").value("/api/trips/calculate-emissions"));
    }

    @Test
    void shouldReturnBadRequestWithCompleteErrorFormat() throws Exception {
        String invalidJson = "{\"distanceKm\":-10,\"tipoVehiculo\":\"GASOLINA\"}";

        mockMvc.perform(post("/api/trips/calculate-emissions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.message").value(org.hamcrest.Matchers.containsString("distanceKm")))
                .andExpect(jsonPath("$.path").value("/api/trips/calculate-emissions"));
    }
}
