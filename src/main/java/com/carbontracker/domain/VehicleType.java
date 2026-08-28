package com.carbontracker.domain;

public enum VehicleType {
    GASOLINA(0.192),
    DIESEL(0.171),
    ELECTRICO(0.053);

    private final double emissionFactorKgCo2ePerKm;

    VehicleType(double emissionFactorKgCo2ePerKm) {
        this.emissionFactorKgCo2ePerKm = emissionFactorKgCo2ePerKm;
    }

    public double getEmissionFactorKgCo2ePerKm() {
        return emissionFactorKgCo2ePerKm;
    }
}
