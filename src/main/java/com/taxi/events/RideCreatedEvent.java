package com.taxi.events;

import java.io.Serializable;

public record RideCreatedEvent(
        Long rideId,
        Long userId,
        Long driverId,
        String pickupLocation,
        String dropoffLocation
) implements Serializable {}