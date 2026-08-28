package com.carbontracker.infrastructure.dto;

import com.carbontracker.domain.VehicleType;

public class TripEmissionResponseDto {

    private double distanceKm;
    private VehicleType tipoVehiculo;
    private double emisionesKgCO2e;

    public TripEmissionResponseDto() {
    }

    public TripEmissionResponseDto(double distanceKm, VehicleType tipoVehiculo, double emisionesKgCO2e) {
        this.distanceKm = distanceKm;
        this.tipoVehiculo = tipoVehiculo;
        this.emisionesKgCO2e = emisionesKgCO2e;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(double distanceKm) {
        this.distanceKm = distanceKm;
    }

    public VehicleType getTipoVehiculo() {
        return tipoVehiculo;
    }

    public void setTipoVehiculo(VehicleType tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    public double getEmisionesKgCO2e() {
        return emisionesKgCO2e;
    }

    public void setEmisionesKgCO2e(double emisionesKgCO2e) {
        this.emisionesKgCO2e = emisionesKgCO2e;
    }
}
