package com.techelevator;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FrontTimesTest {
    @Test
    public void test_generate_string(){
        String[] inputStrings = new String[]{
                "Hello",
                "World",
                "MMMM",
                "Me",
                "I",
                ""
        };
        int[] inputInts = new int[]{
                4,
                0,
                2,
                3,
                7,
                4
        };
        String[] expectedOutputs = new String[]{
                "HelHelHelHel",
                "",
                "MMMMMM",
                "MeMeMe",
                "IIIIIII",
                ""
        };

        FrontTimes front = new FrontTimes();
        String result;
        for (int i=0; i<inputStrings.length; i++){
            result = front.generateString(inputStrings[i], inputInts[i]);
            assertEquals(expectedOutputs[i], result, "String is not formatted correctly");
        }

    }
}
