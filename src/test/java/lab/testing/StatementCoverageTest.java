package lab.testing;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StatementCoverageTest {
    @Test
    void appliesThePassAndFailRulesInASingleRun() {
        // Lượt 1 đạt (+10); lượt 2 không đạt (-20).
        assertEquals(-10, new TwoRoundScore().score(true, false));
    }

    @Test
    void printsTheDemonstrationScore() {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream captured = new PrintStream(bytes, false, StandardCharsets.UTF_8)) {
            System.setOut(captured);
            TwoRoundScore.main(new String[0]);
        } finally {
            System.setOut(original);
        }
        assertEquals("Điểm: -10" + System.lineSeparator(), bytes.toString(StandardCharsets.UTF_8));
    }
}
