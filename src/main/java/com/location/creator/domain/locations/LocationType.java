package com.location.creator.domain.locations;

import com.location.creator.persistence.entities.LocationTypeFieldEmbeddable;

import java.util.List;

public record LocationType(
        String eid,
        String name,
        LocationTypes type,
        List<LocationTypeFieldEmbeddable> fields
) {
}
