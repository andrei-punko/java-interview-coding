package by.andd3dfx.game.adventofcode.y2026;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;

class Day1DustyShedTest {

    @Test
    void analyze() throws IOException {
        assertThat(Day1DustyShed.analyze("/game/y2026-day1_dusty_shed.txt")).isEqualTo(186276);
    }
}
