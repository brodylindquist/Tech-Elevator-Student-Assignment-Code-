package com.techelevator;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class FinderTest {

    @Test
    public void findLargest_positives_no_duplicates() {
        // Arrange
        Finder finder = new Finder();
        List<Integer> numbers = Arrays.asList(11, 200, 43, 84, 9917, 4321, 33333, 1, 8997);

        // Act
        Integer largest = finder.findLargest(numbers);

        // Assert
        assertEquals(Integer.valueOf(33333), largest);
    }

    @Test
    public void findLargest_negatives_no_duplicates() {
        // Arrange
        Finder finder = new Finder();
        List<Integer> numbers = Arrays.asList(-2, -200, -3, -45, -6);

        // Act
        Integer largest = finder.findLargest(numbers);

        // Assert
        assertEquals(Integer.valueOf(-2), largest);
    }

    @Test
    public void findLargest_mixed_with_duplicates() {
        // Arrange
        Finder finder = new Finder();
        List<Integer> numbers = Arrays.asList(-2, 200, 3, 200, -45, 3, 0);

        // Act
        Integer largest = finder.findLargest(numbers);

        // Assert
        assertEquals(Integer.valueOf(200), largest);
    }

    @Test
    public void findLargest_empty_list() {
        // Arrange
        Finder finder = new Finder();
        List<Integer> numbers = Arrays.asList();

        // Act
        Integer largest = finder.findLargest(numbers);

        // Assert
		assertNull(largest);
    }

}
