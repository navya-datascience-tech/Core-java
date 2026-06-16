import java.util.Scanner;
public class Largestnumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);

        System.out.print("Enter first  number: ");
        int num1 = sc.nextInt();
       
        System.out.print("Enter second number: ");
        
        int num2= sc.nextInt();
        if (num1 >  num2) {
            System.out.println("Number one is largest  Number:" +num1);
        } else {
            System.out.println("number second is smallest 14 Number:" +num2);
        }
        
     sc.close();
	}

}
