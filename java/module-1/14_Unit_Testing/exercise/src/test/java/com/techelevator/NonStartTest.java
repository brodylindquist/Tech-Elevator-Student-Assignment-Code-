package com.techelevator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class NonStartTest {
    NonStart nonStart;
    @BeforeEach
    public void Initialize(){
        nonStart = new NonStart();
    }

    @Test
    public void combine_hello_goodbye(){
        assertEquals("elloOOdbye", nonStart.getPartialString("Hello", "GOOdbye"));
    }
    @Test
    public void combine_h_g(){
        assertEquals("", nonStart.getPartialString("h", "g"));
    }
}
