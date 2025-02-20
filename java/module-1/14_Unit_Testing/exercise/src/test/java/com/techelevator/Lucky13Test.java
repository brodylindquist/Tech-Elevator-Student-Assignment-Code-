package com.techelevator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
public class Lucky13Test {
    Lucky13 testSubject;

    @BeforeEach
    public void Initialize(){
        testSubject = new Lucky13();
    }

    @Test
    public void test_1_2_3_4_return_false(){
        assertFalse(testSubject.getLucky(new int[]{1,2,3,4}));
    }
    @Test
    public void test_0_2_4_return_true(){
        assertTrue(testSubject.getLucky(new int[]{0,2,4}));
    }
    @Test
    public void test_1_4_5_return_false(){
        assertFalse(testSubject.getLucky(new int[]{1,4,5}));
    }
    @Test
    public void test_neg1_2_3_5_return_false(){
        assertFalse(testSubject.getLucky(new int[]{-1,2,3,5}));
    }
    @Test
    public void test_empty_return_true(){
        assertTrue(testSubject.getLucky(new int[]{}));
    }
}
