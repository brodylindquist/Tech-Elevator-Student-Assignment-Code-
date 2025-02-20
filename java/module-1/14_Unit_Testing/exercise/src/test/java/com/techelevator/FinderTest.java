package com.techelevator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FinderTest {

    Finder finder;

    @BeforeEach
    public void Initialize(){
        finder = new Finder();
    }

    @Test
    public void test_largest_int(){
        ArrayList[] testInts = new ArrayList[]{
                new ArrayList<Integer>(Arrays.asList(0,1,2,3,4,5)),
                new ArrayList<Integer>(Arrays.asList(2)),
                new ArrayList<Integer>(Arrays.asList(-5,0,4)),
                new ArrayList<Integer>(Arrays.asList()),
        };
        Object[] largestInts = new Object[]{
                5,
                2,
                4,
                null
        };
        String[] errorMessages = new String[]{
                "Incorrect largest number",
                "Incorrect largest number",
                "Incorrect largest number",
                "Does not return null on empty array"
        };

        for (int i=0; i<testInts.length; i++){
            Object supposedLargest = finder.findLargest(testInts[i]);
            if (largestInts[i] == null){
                assertEquals(supposedLargest, null, errorMessages[i]);
            }
            assertEquals(supposedLargest, largestInts[i], errorMessages[i]);
        }
    }

}
