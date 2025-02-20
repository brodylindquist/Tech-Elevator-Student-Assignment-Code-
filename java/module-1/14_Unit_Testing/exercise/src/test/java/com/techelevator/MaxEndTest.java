package com.techelevator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class MaxEndTest {
    MaxEnd3 maxEnd;

    @BeforeEach
    public void Initialize(){
        maxEnd = new MaxEnd3();
    }

    @Test
    public void test_1_2_3_return_3_3_3(){
        assertArrayEquals(new int[]{3,3,3}, maxEnd.makeArray(new int[]{1,2,3}));
    }
    @Test
    public void test_3_2_1_return_3_3_3(){
        assertArrayEquals(new int[]{3,3,3}, maxEnd.makeArray(new int[]{3,2,1}));
    }
    @Test
    public void test_0_3_0_return_0_0_0(){
        assertArrayEquals(new int[]{0,0,0}, maxEnd.makeArray(new int[]{0,3,0}));
    }
    @Test
    public void test_neg1_6_neg4_return_neg1_neg1_neg1(){
        assertArrayEquals(new int[]{-1,-1,-1}, maxEnd.makeArray(new int[]{-1,6,-4}));
    }
}
