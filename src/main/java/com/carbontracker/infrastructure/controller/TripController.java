package com.carbontracker.infrastructure.controller;

import com.carbontracker.application.CalculateTripEmissionsUseCase;
import com.carbontracker.infrastructure.dto.CalculateTripRequestDto;
import com.carbontracker.infrastructure.dto.TripEmissionResponseDto;
import com.carbontracker.infrastructure.mapper.TripMapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TripController {

    private final CalculateTripEmissionsUseCase calculateTripEmissionsUseCase;
    private final TripMapper tripMapper;

    public TripController(CalculateTripEmissionsUseCase calculateTripEmissionsUseCase, TripMapper tripMapper) {
        this.calculateTripEmissionsUseCase = calculateTripEmissionsUseCase;
        this.tripMapper = tripMapper;
    }

    @PostMapping("/trips/calculate-emissions")
    public ResponseEntity<TripEmissionResponseDto> calculateEmissions(@Valid @RequestBody CalculateTripRequestDto request) {
        double emissions = calculateTripEmissionsUseCase.calculate(request.getDistanceKm(), request.getTipoVehiculo());
        return ResponseEntity.ok(new TripEmissionResponseDto(request.getDistanceKm(), request.getTipoVehiculo(), emissions));
    }
}
