package com.tnsif.testingprogram;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;


//checking multiple customer users
public class EmailTest {

        
        @ParameterizedTest
        @ValueSource(strings= {
                        "user@gamil.com",
                        "rashmi@gmail.com",
                        "srusti9@gmail.com"
                        
        })
        void emailtest(String email) {
                boolean result=email.contains("@");
                
                System.out.println(email+" :"+result);
                
                assertTrue(result);
        }
        
        
}



