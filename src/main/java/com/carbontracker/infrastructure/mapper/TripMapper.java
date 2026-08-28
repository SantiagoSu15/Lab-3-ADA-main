package com.carbontracker.infrastructure.mapper;

import com.carbontracker.domain.Trip;
import com.carbontracker.infrastructure.dto.CalculateTripRequestDto;
import com.carbontracker.infrastructure.dto.TripEmissionResponseDto;

public class TripMapper {

    public Trip toDomain(CalculateTripRequestDto request) {
        return new Trip(request.getDistanceKm(), request.getTipoVehiculo());
    }

    public TripEmissionResponseDto toResponse(Trip trip) {
        return new TripEmissionResponseDto(
                trip.getDistanceKm(),
                trip.getVehicleType(),
                trip.calculateEmissionsKgCo2e()
        );
    }
}
