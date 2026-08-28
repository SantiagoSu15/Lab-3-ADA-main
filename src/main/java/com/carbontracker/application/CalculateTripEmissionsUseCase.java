package com.carbontracker.application;

import com.carbontracker.domain.Trip;
import com.carbontracker.domain.VehicleType;

public class CalculateTripEmissionsUseCase {

    public double calculate(double distanceKm, VehicleType vehicleType) {
        Trip trip = new Trip(distanceKm, vehicleType);
        return trip.calculateEmissionsKgCo2e();
    }
}
