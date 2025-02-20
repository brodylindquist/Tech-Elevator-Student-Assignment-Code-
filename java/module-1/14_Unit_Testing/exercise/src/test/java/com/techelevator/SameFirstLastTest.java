package com.techelevator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SameFirstLastTest {
    SameFirstLast subject;
    @BeforeEach
    public void Initialize(){
        subject = new SameFirstLast();
    }

    @Test
    public void array_1_2_3_4_5_return_false(){
        assertFalse(subject.isItTheSame(new int[]{1,2,3,4,5}));
    }
    @Test
    public void array_1_return_true(){
        assertTrue(subject.isItTheSame(new int[]{1}));
    }
    @Test
    public void array_empty_return_false(){
        assertFalse(subject.isItTheSame(new int[]{}));
    }
    @Test
    public void array_5_2_3_4_5_return_true(){
        assertTrue(subject.isItTheSame(new int[]{5,2,3,4,5}));
    }
}
