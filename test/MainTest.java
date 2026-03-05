import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    @DisplayName("should return true given even value")
    void isEven() {
        assertEquals(true, Main.isEven(2));
        assertEquals(true, Main.isEven(0));
        assertEquals(true, Main.isEven(10));
        assertEquals(true, Main.isEven(100));

        assertEquals(false, Main.isEven(3));
        assertEquals(false, Main.isEven(13));
        assertEquals(false, Main.isEven(133));
    }

    @Test
    void isOdd() {
        assertEquals(true, Main.isOdd(1));
    }
}