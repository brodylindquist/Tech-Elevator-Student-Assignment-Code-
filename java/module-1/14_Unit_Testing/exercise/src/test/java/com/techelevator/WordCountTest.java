package com.techelevator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.HashMap;
import java.util.Map;

public class WordCountTest {
    WordCount counter;
    @BeforeEach
    public void Initialize(){
        counter = new WordCount();
    }

    @Test
    public void test_no_repeats(){
        Map<String, Integer> expected = new HashMap<>();
        expected.put("Hello", 1);
        expected.put("World", 1);

        Map<String, Integer> result = counter.getCount(new String[]{"Hello", "World"});

        assertEquals(expected, result);
    }
    @Test
    public void test_partial_repeats(){
        Map<String, Integer> expected = new HashMap<>();
        expected.put("Hello", 2);
        expected.put("World", 1);

        Map<String, Integer> result = counter.getCount(new String[]{"Hello","Hello", "World"});

        assertEquals(expected, result);
    }
    @Test
    public void test_all_repeats(){
        Map<String, Integer> expected = new HashMap<>();
        expected.put("Hello", 3);
        expected.put("World", 2);

        Map<String, Integer> result = counter.getCount(new String[]{"Hello","Hello","Hello", "World", "World"});

        assertEquals(expected, result);
    }
    @Test
    public void test_empty(){
        Map<String, Integer> expected = new HashMap<>();

        Map<String, Integer> result = counter.getCount(new String[]{});

        assertEquals(expected, result);
    }
}
