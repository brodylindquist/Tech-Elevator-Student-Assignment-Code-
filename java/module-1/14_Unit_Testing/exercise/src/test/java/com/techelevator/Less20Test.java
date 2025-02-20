package com.techelevator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class Less20Test {

    Less20 less20;

    @BeforeEach
    public void Initialize(){
        less20 = new Less20();
    }

    @Test
    public void input_18_return_true(){
        assertTrue(less20.isLessThanMultipleOf20(18), "False negative");
    }
    @Test
    public void input_119_return_true(){
        assertTrue(less20.isLessThanMultipleOf20(18), "False negative");
    }
    @Test
    public void input_37_return_false(){
        assertFalse(less20.isLessThanMultipleOf20(18), "False positive");
    }
    @Test
    public void input_60_return_false(){
        assertFalse(less20.isLessThanMultipleOf20(18), "False positive");
    }

}
