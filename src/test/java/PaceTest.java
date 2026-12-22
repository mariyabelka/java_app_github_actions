import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PaceTest {
    @Test
    void formatsPaceWithTwoSecondDigits() {
        assertEquals("5:05 min/km", Pace.calculate(5000, 1525));
    }

    @Test
    void roundsToNextMinute() {
        assertEquals("5:00 min/km", Pace.calculate(3000, 899));
    }

    @Test
    void rejectsZeroDistance() {
        assertThrows(IllegalArgumentException.class, () -> Pace.calculate(0, 100));
    }

    @Test
    void rejectsNegativeTime() {
        assertThrows(IllegalArgumentException.class, () -> Pace.calculate(1000, -1));
    }
}
