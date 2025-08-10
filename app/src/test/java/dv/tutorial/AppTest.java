package dv.tutorial;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class AppTest {
    @Test void addsNumbers() {
        assertEquals(5, App.add(2, 3));
        assertEquals(0, App.add(-1, 1));
    }

    @Test void subtractsNumbers() {
        assertEquals(2, App.subtract(5, 3));
        assertEquals(-5, App.subtract(0, 5));
    }
}
