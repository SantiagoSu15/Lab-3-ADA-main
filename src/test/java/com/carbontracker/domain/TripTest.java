package com.carbontracker.domain;

import com.carbontracker.domain.exception.InvalidDistanceException;
import com.carbontracker.domain.exception.UnsupportedVehicleTypeException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TripTest {

    @Test
    void shouldCalculateGasolineEmissions() {
        Trip trip = new Trip(100.0, VehicleType.GASOLINA);

        assertEquals(19.2, trip.calculateEmissionsKgCo2e());
    }

    @Test
    void shouldCalculateDieselEmissions() {
        Trip trip = new Trip(100.0, VehicleType.DIESEL);

        assertEquals(17.1, trip.calculateEmissionsKgCo2e());
    }

    @Test
    void shouldCalculateElectricEmissions() {
        Trip trip = new Trip(100.0, VehicleType.ELECTRICO);

        assertEquals(5.3, trip.calculateEmissionsKgCo2e());
    }

    @Test
    void shouldReturnZeroWhenDistanceIsZero() {
        Trip trip = new Trip(0.0, VehicleType.GASOLINA);

        assertEquals(0.0, trip.calculateEmissionsKgCo2e());
    }

    @Test
    void shouldRejectNegativeDistance() {
        assertThrows(InvalidDistanceException.class, () -> new Trip(-1.0, VehicleType.GASOLINA));
    }

    @Test
    void shouldRejectNaNDistance() {
        assertThrows(InvalidDistanceException.class, () -> new Trip(Double.NaN, VehicleType.GASOLINA));
    }

    @Test
    void shouldRejectInfiniteDistance() {
        assertThrows(InvalidDistanceException.class, () -> new Trip(Double.POSITIVE_INFINITY, VehicleType.GASOLINA));
    }

    @Test
    void shouldRejectUnsupportedVehicleType() {
        assertThrows(UnsupportedVehicleTypeException.class, () -> new Trip(50.0, null));
    }
}
