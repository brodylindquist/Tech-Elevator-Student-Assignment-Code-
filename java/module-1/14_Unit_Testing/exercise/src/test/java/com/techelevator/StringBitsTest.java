package com.techelevator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class StringBitsTest {
    StringBits subject;
    @BeforeEach
    public void Initialize(){
        subject = new StringBits();
    }

    @Test
    public void hello_returns_hlo(){
        assertEquals("hlo", subject.getBits("hello"));
    }
    @Test
    public void empty_returns_empty(){
        assertEquals("", subject.getBits(""));
    }
    @Test
    public void HhEeLlLlOo_returns_HELLO(){
        assertEquals("HELLO", subject.getBits("HhEeLlLlOo"));
    }

}
