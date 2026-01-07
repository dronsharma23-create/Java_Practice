// Program to take input from user and
// perform Addition,Substraction,Multiplication,Division
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        System.out.println("Taking input from the user");
        Scanner sc = new Scanner (System.in); 
        System.out.println("Enter 1st number");
        int a = sc.nextInt();
        System.out.println("Enter 2nd number");
         int b = sc.nextInt();
        int sum = a + b;
        int sub = a - b;
        int mul = a * b;
        float div = (float)a / b;
        System.out.println("The sum of these numbers is");
        System.out.println(sum);
        System.out.println("The difference of these numbers is");
        System.out.println(sub);
        System.out.println("The product of these numbers is");
        System.out.println(mul);
        System.out.println("The quotient of these numbers is");
        System.out.println(div);
    }
}
