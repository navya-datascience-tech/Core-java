package com.tnsif.testingprogram;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class Onlineshoping {

	@Test
    void withdrawTest() {
		int mobileprice=60000;
		int headphoneprice=5000;
		int balance=100000;
		
        int Totalspent=mobileprice + headphoneprice;
			
		int remaining =balance-Totalspent;
		System.out.println("Total amount in account:"+balance);
            System.out.println("Total Spent amount:"+Totalspent);
            System.out.println("remaining balance: "+remaining);
            
            assertEquals(35000, remaining);
    }

}


