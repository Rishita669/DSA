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
        if(p==2){
            return true;
        }
        for(int i = 2; i<=Math.sqrt(p); i++){
            if(p%i==0){
                return false;
            }
        }
        return true;
       }
       // Print all primes in a range
       public static void primesInRange(int pr){
        for( int i=2; i<=pr; i++){
            if(isPrime(i)){
                System.out.println(i + " ");
            }
        }
       }
       // Convert a bim=nary to decimal
       public static void binaryToDecimal(int bin){
        int dec = 0;
        int pow = 0;
        while(bin>0){
            int lastdigit = bin%10;
            dec += (lastdigit*Math.pow(2,pow));
            pow++;
            bin=bin/10;
        }
        System.out.println("The decimal equivalent is: " + dec);
       }
       // Convert a decimal to binary
       public static void decimalToBinary(int decimal){
        int binary = 0;
        int power = 0;
        while(decimal>0){
            int rem = decimal%2;
            binary += (rem*Math.pow(10,power));
            power++;
            decimal = decimal/2;
        }
        System.out.println("The binary equivalent is: " + binary);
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
            System.out.print("Enter the range to print all primes: ");
            int pr = sc.nextInt();
            primesInRange(pr);
            System.out.println("Enter the binary number to convert it into decimal: ");
            int bin = sc.nextInt();
            binaryToDecimal(bin);
            System.out.println("Enter the decimal number to convert it into binary: ");
            int decimal = sc.nextInt();
            decimalToBinary(decimal);
       }
     
}
