package lab.testing;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PathCoverageTest {
    @ParameterizedTest(name = "Hai lượt ({0}, {1}) cho kết quả {2}")
    @CsvSource({
        "true,  true,   30",
        "true,  false, -10",
        "false, true,   10",
        "false, false, -30"
    })
    void scoresEachFeasiblePath(boolean firstPassed, boolean secondPassed, int expectedScore) {
        assertEquals(expectedScore, new TwoRoundScore().score(firstPassed, secondPassed));
    }
}
