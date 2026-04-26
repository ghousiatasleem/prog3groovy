package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {
    @Test
    public  void testAddition(){
        double num1 = 5;
        double num2 =10;
        double expectedsum = num1 + num2;
        double actualsum = num1 +num2;
        assertEquals(expectedsum,actualsum,0.01);
    }
}
