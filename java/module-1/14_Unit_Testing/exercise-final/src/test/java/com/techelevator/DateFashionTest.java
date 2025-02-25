package com.techelevator;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class DateFashionTest {

	@Test
	public void atLeastOneDateNotStylish_DontGetTable() {
		// Arrange
		DateFashion exercises = new DateFashion();

		// Assert
		assertEquals(0, exercises.getATable(2, 2));
		assertEquals(0, exercises.getATable(0, 0));
		assertEquals(0, exercises.getATable(2, 7));
		assertEquals(0, exercises.getATable(2, 9));
	}

	@Test
	public void bothDatesStylish_MaybeGetTable() {
		// Arrange
		DateFashion exercises = new DateFashion();

		// Assert
		assertEquals(1, exercises.getATable(3, 3));
		assertEquals(1, exercises.getATable(7, 7));
		assertEquals(1, exercises.getATable(3, 7));
	}

	@Test
	public void eitherDateVeryStylish_AlwaysGetTable() {
		// Arrange
		DateFashion exercises = new DateFashion();

		// Assert
		assertEquals(2, exercises.getATable(8, 3));
		assertEquals(2, exercises.getATable(3, 8));
	}

}
