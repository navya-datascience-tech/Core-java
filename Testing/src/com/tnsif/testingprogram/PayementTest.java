package com.tnsif.testingprogram;
//UPI or payment gateway testing


import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.RepeatedTest;

public class PayementTest {
      
      @RepeatedTest(5)
      
      void paymentTest() {
              
              boolean server=true;
              System.out.println("payment server :"+server);
              
              assertTrue(server);
      }

}




