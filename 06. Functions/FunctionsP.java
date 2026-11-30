import java.util.*;
public class FunctionsP {
        // Product of a and b 
        public static int product(int a, int b){
            int product = a*b;
            return product;
        }
       // Factorial of a number n
       public static int factorial(int n){
            int f = 1;
            for(int i=1; i<=n; i++){
                f = f*i;
            }
            return f;
       }
       public static void main(String [] args){
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the first number: ");
            int a = sc.nextInt();
            System.out.print("Enter the second number: ");
            int b = sc.nextInt();
            System.out.println("The product of " + a + " and " + b + " is: " + product(a, b));
            System.out.print("Enter a number to find it's factorial: ");
            int n = sc.nextInt();
            System.out.println("The factorial of " + n + " is: " + factorial(n));
       }
     
}
