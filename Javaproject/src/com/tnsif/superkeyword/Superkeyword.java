package com.tnsif.superkeyword;
class user1{
	user1(){
		System.out.println("User account is granted");
	}
}
class Adminuser extends user1{
	Adminuser(){
		super();
		System.out.println("Adminuser account is created");
	}
}

public class Superkeyword {

	public static void main(String[] args) {
		Adminuser a=new Adminuser();
	}

}
