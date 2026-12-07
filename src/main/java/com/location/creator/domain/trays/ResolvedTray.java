package com.location.creator.domain.trays;

import com.location.creator.domain.locations.LocationNode;

import java.util.List;

public record ResolvedTray(Tray tray, List<LocationNode> path) {
}
