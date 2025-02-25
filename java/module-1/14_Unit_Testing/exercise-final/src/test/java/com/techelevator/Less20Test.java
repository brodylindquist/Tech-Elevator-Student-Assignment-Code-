package com.techelevator;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class Less20Test {

	@Test
	public void within1LessTest_ExpectTrue() {
		// Arrange
		Less20 exercises = new Less20();

		// Assert
		assertTrue(exercises.isLessThanMultipleOf20(19));
		assertFalse(exercises.isLessThanMultipleOf20(21));
		assertTrue(exercises.isLessThanMultipleOf20(39));
		assertFalse(exercises.isLessThanMultipleOf20(41));
	}

	@Test
	public void within2LessTest_ExpectTrue() {
		// Arrange
		Less20 exercises = new Less20();

		// Assert
		assertTrue(exercises.isLessThanMultipleOf20(18));
		assertFalse(exercises.isLessThanMultipleOf20(22));
		assertTrue(exercises.isLessThanMultipleOf20(38));
		assertFalse(exercises.isLessThanMultipleOf20(42));
	}

	@Test
	public void within3Test_ExpectFalse() {
		// Arrange
		Less20 exercises = new Less20();

		// Assert
		assertFalse(exercises.isLessThanMultipleOf20(17));
		assertFalse(exercises.isLessThanMultipleOf20(23));
		assertFalse(exercises.isLessThanMultipleOf20(3));
		assertFalse(exercises.isLessThanMultipleOf20(37));
		assertFalse(exercises.isLessThanMultipleOf20(43));
	}

}
