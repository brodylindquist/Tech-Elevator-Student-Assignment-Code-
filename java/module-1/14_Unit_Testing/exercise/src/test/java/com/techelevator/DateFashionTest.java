package com.techelevator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DateFashionTest {

    DateFashion date;

    @BeforeEach
    public void initialize() {
        date = new DateFashion();
    }

    @Test
    public void you_8_them_3_return_2(){
        assertEquals(date.getATable(8,3), 2, "You should be getting a table");
    }
    @Test
    public void you_3_them_8_return_2(){
        assertEquals(date.getATable(3,8), 2, "You should be getting a table");
    }
    @Test
    public void you_7_them_3_return_1(){
        assertEquals(date.getATable(7,3), 1, "You should maybe be getting a table");
    }
    @Test
    public void you_3_them_7_return_1(){
        assertEquals(date.getATable(3,7), 1, "You should maybe be getting a table");
    }
    @Test
    public void you_2_them_10_return_0(){
        assertEquals(date.getATable(2,10), 0, "You should not getting a table");
    }
    @Test
    public void you_10_them_2_return_0(){
        assertEquals(date.getATable(10,2), 0, "You should not getting a table");
    }
    @Test
    public void you_0_them_0_return_0(){
        assertEquals(date.getATable(0,0), 0, "You should not getting a table");
    }
}
