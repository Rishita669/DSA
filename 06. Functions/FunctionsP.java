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
       //Bionomial Coefficient
       public static int binomialCoefficient(int n, int r){
           int n_fact = factorial(n);
           int r_fact = factorial(r) ;
           int n_r_fact = factorial(n-r);
           int binomialCoefficient = (n_fact)/(r_fact*n_r_fact);
           return binomialCoefficient; 
       }
       // Check a number is prime or not
       public static boolean isPrime(int p){
        boolean isPrime = true;
        for(int i=2; i<=p-1; i++){
            if(p%i==0){
                isPrime = false;
                break;
            }
        }
        return isPrime;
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
            System.out.print("Enter the value of n: ");
            n = sc.nextInt();
            System.out.print("Enter the value of r: ");
            int r = sc.nextInt();
            System.out.println("The binomial coefficient of " + n + " and " + r + " is: " + binomialCoefficient(n,r));
            System.out.println("Enter the number to check whether it is prime or not: ");
            int p = sc.nextInt();
            if(isPrime(p)){
                System.out.println("The number is prime");
            }
            else{
                System.out.println("The number is not prime");
            }
       }
     
}
