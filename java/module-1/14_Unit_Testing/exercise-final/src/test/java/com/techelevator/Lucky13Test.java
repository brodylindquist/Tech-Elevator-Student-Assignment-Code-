package com.techelevator;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class Lucky13Test {

    @Test
    public void null_ExpectTrue() {
        // Arrange
        Lucky13 lucky = new Lucky13();

        // Assert
		assertTrue(lucky.getLucky(null));
    }

    @Test
    public void arrayWithNo1sOr0s_ExpectTrue() {
        // Arrange
        Lucky13 lucky = new Lucky13();

        // Assert
		assertTrue(lucky.getLucky(new int[] { 0, 2, 4 }));
		assertTrue(lucky.getLucky(new int[] {}));
    }

    @Test
    public void arrayWithAll1sOr0s_ExpectFalse() {
        // Arrange
        Lucky13 lucky = new Lucky13();

        // Assert
		assertFalse(lucky.getLucky(new int[] { 1, 1, 1 }));
		assertFalse(lucky.getLucky(new int[] { 3, 3, 3 }));
		assertFalse(lucky.getLucky(new int[] { 1, 3 }));
    }

}
