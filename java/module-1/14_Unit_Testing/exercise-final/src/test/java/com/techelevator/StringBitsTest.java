package com.techelevator;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class StringBitsTest {

	@Test
	public void null_ExpectEmptyString() {
		// Assert
		StringBits exercises = new StringBits();

		// Arrange
		assertEquals("", exercises.getBits(null));
	}

	@Test
	public void stringLength0_ExpectEmptyString() {
		// Assert
		StringBits exercises = new StringBits();

		// Arrange
		assertEquals("", exercises.getBits(""));
	}

	@Test
	public void stringLength1_ExpectSameString() {
		// Assert
		StringBits exercises = new StringBits();

		// Arrange
		assertEquals("H", exercises.getBits("H"));
	}

	@Test
	public void stringLength2OrMore_ExpectAlternateLetters() {
		// Assert
		StringBits exercises = new StringBits();

		// Arrange
		assertEquals("Js", exercises.getBits("Josh"));
		assertEquals("Tc lvtr", exercises.getBits("Tech Elevator"));
	}

	@Test
	public void nullString_ExpectEmptyString() {
		// Assert
		StringBits exercises = new StringBits();

		// Arrange
		assertEquals("", exercises.getBits(null));
	}

}
