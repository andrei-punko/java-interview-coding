package by.andd3dfx.game.adventofcode.y2026;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;

class Day1DustyShedTest {

    @Test
    void analyzePart1() throws IOException {
        assertThat(Day1DustyShed.analyzePart1("/game/y2026-day1_dusty_shed.txt")).isEqualTo(186276);
    }

    @Test
    void analyzePart2() throws IOException {
        assertThat(Day1DustyShed.analyzePart2("/game/y2026-day1_dusty_shed.txt")).isEqualTo(193050);
    }
}
