
package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    void testAddition() {
        assertEquals(30.0, 10 + 20);
    }

    @Test
    void testSubtraction() {
        assertEquals(10.0, 20 - 10);
    }

    @Test
    void testMultiplication() {
        assertEquals(50.0, 10 * 5);
    }

    @Test
    void testDivision() {
        assertEquals(5.0, 20.0 / 4);
    }
}
