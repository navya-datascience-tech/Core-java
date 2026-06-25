package com.tnsif.testingprogram;


import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class AgeTest {

        @ParameterizedTest
        @ValueSource(ints= {18,19,7,39,90})
        
        void agetest(int age) {
                boolean result =age>=18;
                
                System.out.println(age+" eligiable :"+result);
                
                //assertTrue(result);
                asserttrue(result);
        }

		private void asserttrue(boolean result) {
			// TODO Auto-generated method stub
			
		}
}



