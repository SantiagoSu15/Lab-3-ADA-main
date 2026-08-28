package com.carbontracker.application;

import com.carbontracker.domain.VehicleType;
import com.carbontracker.domain.exception.InvalidDistanceException;
import com.carbontracker.domain.exception.UnsupportedVehicleTypeException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculateTripEmissionsUseCaseTest {

    private final CalculateTripEmissionsUseCase useCase = new CalculateTripEmissionsUseCase();

    @Test
    void shouldCalculateGasolineEmissions() {
        assertEquals(19.2, useCase.calculate(100.0, VehicleType.GASOLINA));
    }

    @Test
    void shouldCalculateDieselEmissions() {
        assertEquals(17.1, useCase.calculate(100.0, VehicleType.DIESEL));
    }

    @Test
    void shouldCalculateElectricEmissions() {
        assertEquals(5.3, useCase.calculate(100.0, VehicleType.ELECTRICO));
    }

    @Test
    void shouldReturnZeroWhenDistanceIsZero() {
        assertEquals(0.0, useCase.calculate(0.0, VehicleType.GASOLINA));
    }

    @Test
    void shouldRejectNegativeDistance() {
        assertThrows(InvalidDistanceException.class, () -> useCase.calculate(-1.0, VehicleType.GASOLINA));
    }

    @Test
    void shouldRejectInfiniteDistance() {
        assertThrows(InvalidDistanceException.class, () -> useCase.calculate(Double.POSITIVE_INFINITY, VehicleType.GASOLINA));
    }

    @Test
    void shouldRejectUnsupportedVehicleType() {
        assertThrows(UnsupportedVehicleTypeException.class, () -> useCase.calculate(50.0, null));
    }
}
