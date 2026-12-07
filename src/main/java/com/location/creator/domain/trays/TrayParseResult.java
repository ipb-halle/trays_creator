package com.location.creator.domain.trays;

import java.util.List;

public record TrayParseResult(List<ResolvedTray> resolved, List<UnresolvedTray> unresolved) {
}
