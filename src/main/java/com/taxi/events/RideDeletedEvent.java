package com.taxi.events;

import java.io.Serializable;

public record RideDeletedEvent(
        Long rideId
) implements Serializable {}