package com.tnsif.testingprogram;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class LoginTest {
@Test
        void loginTest(){
                LoginService l=new LoginService();
                
                boolean result=l.login("admin", "1234");
                System.out.println("login status "+result);
               
                assertTrue(result);
                
        }
}



