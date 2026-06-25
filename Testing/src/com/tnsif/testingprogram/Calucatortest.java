package com.tnsif.testingprogram;



import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class Calucatortest {
        
@Test
        void additionTest() {
                
        Calculator c=new Calculator();
        
        int result=c.add(2, 5);
        
        System.out.println("addition result "+result);
        
        assertEquals(7, result);
        }
}



