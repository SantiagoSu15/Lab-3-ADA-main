package com.carbontracker.domain;

import com.carbontracker.domain.exception.InvalidDistanceException;
import com.carbontracker.domain.exception.UnsupportedVehicleTypeException;

public class Trip {

    private static final int SCALE = 2;
    private static final double ZERO_DISTANCE = 0.0;

    private final double distanceKm;
    private final VehicleType vehicleType;

    public Trip(double distanceKm, VehicleType vehicleType) {
        validateDistance(distanceKm);
        validateVehicleType(vehicleType);

        this.distanceKm = distanceKm;
        this.vehicleType = vehicleType;
    }

    public double calculateEmissionsKgCo2e() {
        double emissions = distanceKm * vehicleType.getEmissionFactorKgCo2ePerKm();
        return roundToTwoDecimals(emissions);
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    private void validateDistance(double distanceKm) {
        if (Double.isNaN(distanceKm) || Double.isInfinite(distanceKm) || distanceKm < ZERO_DISTANCE) {
            throw new InvalidDistanceException("Distance must be a valid non-negative number.");
        }
    }

    private void validateVehicleType(VehicleType vehicleType) {
        if (vehicleType == null) {
            throw new UnsupportedVehicleTypeException("Vehicle type is required.");
        }
    }

    private double roundToTwoDecimals(double value) {
        return Math.round(value * Math.pow(10, SCALE)) / Math.pow(10, SCALE);
    }
}
