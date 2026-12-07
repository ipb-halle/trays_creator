package com.location.creator.domainTest;

import com.location.creator.domain.locations.LocationNode;
import com.location.creator.domain.locations.LocationTypes;
import com.location.creator.domain.parsers.ParseResult;
import com.location.creator.domain.parsers.StandortParser;
import com.location.creator.domain.trays.UnresolvedReason;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;


public class StandortParserTest {

    @ParameterizedTest
    @MethodSource("resolvedCases")
    public void parsePath_resolvesValidStandort(String path, List<LocationNode> expectedNodes) {


        ParseResult parseResult = StandortParser.parsePath(path);
        List<LocationNode> locationNodes = parseResult.resolvedNodes();

        assertThat(locationNodes).containsExactlyElementsOf(expectedNodes);
        assertThat(parseResult.reason()).isNull();
        assertThat(parseResult.isResolved()).isTrue();
    }

    public static Stream<Arguments> resolvedCases() {
        return Stream.of(
                Arguments.of("R2-208K1-3", List.of(
                        new LocationNode(LocationTypes.ROOM, "R2-208", "R2-208"),
                        new LocationNode(LocationTypes.REFRIGERATOR, "K1", "R2-208.K1"),
                        new LocationNode(LocationTypes.SHELF, "3", "3"))),
                Arguments.of("R2-304G1-5", List.of(
                        new LocationNode(LocationTypes.ROOM, "R2-304", "R2-304"),
                        new LocationNode(LocationTypes.FREEZER, "G1", "R2-304.G1"),
                        new LocationNode(LocationTypes.DRAWER, "5", "5"))),
                Arguments.of("R003.K3", List.of(
                        new LocationNode(LocationTypes.ROOM, "R003", "R003"),
                        new LocationNode(LocationTypes.REFRIGERATOR, "K3", "R003.K3"))),
                Arguments.of("R2-109P1", List.of(
                        new LocationNode(LocationTypes.ROOM, "R2-109", "R2-109"),
                        new LocationNode(LocationTypes.BENCH, "P1", "R2-109.P1"))),
                Arguments.of("R.104.G.1.1", List.of(
                        new LocationNode(LocationTypes.ROOM, "R104", "R104"),
                        new LocationNode(LocationTypes.FREEZER, "G1", "R104.G1"),
                        new LocationNode(LocationTypes.DRAWER, "1", "1"))),
                Arguments.of("R002.G11.2", List.of(
                        new LocationNode(LocationTypes.ROOM, "R002", "R002"),
                        new LocationNode(LocationTypes.FREEZER, "G11", "R002.G11"),
                        new LocationNode(LocationTypes.DRAWER, "2", "2"))),
                Arguments.of("r2-208k1-3", List.of(
                        new LocationNode(LocationTypes.ROOM, "R2-208", "R2-208"),
                        new LocationNode(LocationTypes.REFRIGERATOR, "K1", "R2-208.K1"),
                        new LocationNode(LocationTypes.SHELF, "3", "3"))),
                Arguments.of("D.106.K.1", List.of(
                        new LocationNode(LocationTypes.ROOM, "D106", "D106"),
                        new LocationNode(LocationTypes.REFRIGERATOR, "K1", "D106.K1"))),
                Arguments.of("R104G.1.1", List.of(
                        new LocationNode(LocationTypes.ROOM, "R104", "R104"),
                        new LocationNode(LocationTypes.FREEZER, "G1", "R104.G1"),
                        new LocationNode(LocationTypes.DRAWER, "1", "1"))),
                Arguments.of("R2-109K1", List.of(
                        new LocationNode(LocationTypes.ROOM, "R2-109", "R2-109"),
                        new LocationNode(LocationTypes.REFRIGERATOR, "K1", "R2-109.K1"))),
                Arguments.of("R2-109K1.6", List.of(
                        new LocationNode(LocationTypes.ROOM, "R2-109", "R2-109"),
                        new LocationNode(LocationTypes.REFRIGERATOR, "K1", "R2-109.K1"),
                        new LocationNode(LocationTypes.SHELF, "6", "6"))),
                Arguments.of("R2-109G.1", List.of(
                        new LocationNode(LocationTypes.ROOM, "R2-109", "R2-109"),
                        new LocationNode(LocationTypes.FREEZER, "G1", "R2-109.G1"))),
                Arguments.of("    R2-109G.1     ", List.of(
                        new LocationNode(LocationTypes.ROOM, "R2-109", "R2-109"),
                        new LocationNode(LocationTypes.FREEZER, "G1", "R2-109.G1"))),
                Arguments.of("R003.K.1", List.of(
                        new LocationNode(LocationTypes.ROOM, "R003", "R003"),
                        new LocationNode(LocationTypes.REFRIGERATOR, "K1", "R003.K1"))),
                Arguments.of("R003.K5", List.of(
                        new LocationNode(LocationTypes.ROOM, "R003", "R003"),
                        new LocationNode(LocationTypes.REFRIGERATOR, "K5", "R003.K5"))),
                Arguments.of("R003.K.6", List.of(
                        new LocationNode(LocationTypes.ROOM, "R003", "R003"),
                        new LocationNode(LocationTypes.REFRIGERATOR, "K6", "R003.K6"))),
                Arguments.of("R003.K.7", List.of(
                        new LocationNode(LocationTypes.ROOM, "R003", "R003"),
                        new LocationNode(LocationTypes.REFRIGERATOR, "K7", "R003.K7"))),
                Arguments.of("R003.K.8", List.of(
                        new LocationNode(LocationTypes.ROOM, "R003", "R003"),
                        new LocationNode(LocationTypes.REFRIGERATOR, "K8", "R003.K8"))),
                Arguments.of("R2-109G1-6", List.of(
                        new LocationNode(LocationTypes.ROOM, "R2-109", "R2-109"),
                        new LocationNode(LocationTypes.FREEZER, "G1", "R2-109.G1"),
                        new LocationNode(LocationTypes.DRAWER, "6", "6"))),
                Arguments.of("R2-304G1-9", List.of(
                        new LocationNode(LocationTypes.ROOM, "R2-304", "R2-304"),
                        new LocationNode(LocationTypes.FREEZER, "G1", "R2-304.G1"),
                        new LocationNode(LocationTypes.DRAWER, "9", "9"))),
                Arguments.of("R2-207P1", List.of(
                        new LocationNode(LocationTypes.ROOM, "R2-207", "R2-207"),
                        new LocationNode(LocationTypes.BENCH, "P1", "R2-207.P1"))),
                Arguments.of("R2-207K1-2", List.of(
                        new LocationNode(LocationTypes.ROOM, "R2-207", "R2-207"),
                        new LocationNode(LocationTypes.REFRIGERATOR, "K1", "R2-207.K1"),
                        new LocationNode(LocationTypes.SHELF, "2", "2"))),
                Arguments.of("R2-208K1-2", List.of(
                        new LocationNode(LocationTypes.ROOM, "R2-208", "R2-208"),
                        new LocationNode(LocationTypes.REFRIGERATOR, "K1", "R2-208.K1"),
                        new LocationNode(LocationTypes.SHELF, "2", "2"))),
                Arguments.of("R2-208K1-5", List.of(
                        new LocationNode(LocationTypes.ROOM, "R2-208", "R2-208"),
                        new LocationNode(LocationTypes.REFRIGERATOR, "K1", "R2-208.K1"),
                        new LocationNode(LocationTypes.SHELF, "5", "5"))),
                Arguments.of("R2-304K1-1", List.of(
                        new LocationNode(LocationTypes.ROOM, "R2-304", "R2-304"),
                        new LocationNode(LocationTypes.REFRIGERATOR, "K1", "R2-304.K1"),
                        new LocationNode(LocationTypes.SHELF, "1", "1")))
        );
    }

    @ParameterizedTest
    @MethodSource("unresolvedClasses")
    public void parsePath_reportsReasonForUnresolvableStandort(String path, UnresolvedReason reason) {
        ParseResult result = StandortParser.parsePath(path);

        assertThat(result.reason()).isEqualTo(reason);
        assertThat(result.resolvedNodes()).isEmpty();
        assertThat(result.isResolved()).isFalse();
    }

    public static Stream<Arguments> unresolvedClasses() {
        return Stream.of(
                Arguments.of(null, UnresolvedReason.EMPTY_PATH),
                Arguments.of("", UnresolvedReason.EMPTY_PATH),
                Arguments.of("        ", UnresolvedReason.EMPTY_PATH),
                Arguments.of("MedikSchHa D", UnresolvedReason.NOT_VALID_ROOM),
                Arguments.of("05621", UnresolvedReason.NOT_VALID_ROOM),
                Arguments.of("R203.6.1.1", UnresolvedReason.NO_DEVICE),
                Arguments.of("R007 Trockla", UnresolvedReason.NO_DEVICE),
                Arguments.of("R2-208K1-3-2", UnresolvedReason.AMBIGUOUS_NUMBERS),
                Arguments.of("Trockenlager", UnresolvedReason.NOT_VALID_ROOM),
                Arguments.of("R2-109P1-2", UnresolvedReason.AMBIGUOUS_NUMBERS),
                Arguments.of("R2-208K1-3-2 ", UnresolvedReason.AMBIGUOUS_NUMBERS),
                Arguments.of("2503702", UnresolvedReason.NOT_VALID_ROOM)
        );
    }
}
