package com.carbontracker.infrastructure.dto;

import com.carbontracker.domain.VehicleType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class CalculateTripRequestDto {

    @NotNull(message = "distanceKm is required")
    @PositiveOrZero(message = "distanceKm must be zero or greater")
    private Double distanceKm;

    @NotNull(message = "tipoVehiculo is required")
    private VehicleType tipoVehiculo;

    public CalculateTripRequestDto() {
    }

    public CalculateTripRequestDto(Double distanceKm, VehicleType tipoVehiculo) {
        this.distanceKm = distanceKm;
        this.tipoVehiculo = tipoVehiculo;
    }

    public Double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(Double distanceKm) {
        this.distanceKm = distanceKm;
    }

    public VehicleType getTipoVehiculo() {
        return tipoVehiculo;
    }

    public void setTipoVehiculo(VehicleType tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }
}
