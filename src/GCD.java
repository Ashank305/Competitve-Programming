import java.util.*;

// What is GCD ?
// GCD(a,b) = max(k > 0 : k | a and k | b) ,
// it means k is the largest number that divides both a and b
// When one of two numbers is 0 then GCD is the other number

// Thinking
// If k divides a and b then k also divides a - b and b
// Like 3 divides 15 and 9 so 3 also divides 15 - 9 = 6 and 9
// GCD of two numbers also divides their difference

// Approach
// Try to make the larger number smaller by replacing it with the difference of the two numbers
// When one of the number becomes 0 the other number left is GCD
// GCD(a,b) = GCD(a - b, b) if a > b
// Do it recursively until one of the number becomes 0
// We will subtract b from a until a becomes smaller than b and then we will subtract a from b until b becomes smaller than a and so on
// This approach can be optimized using modulo operator
// Like subtracting will stop once a becomes less than b
// Which happens to be a % b times and then we can directly replace a with a % b and b with b % a and so on


// So Euclidean Algorithm is based on the principle that GCD of two numbers also divides their difference
// Instead of repeatedly subtracting the smaller number from the larger one, we can use the modulo operator to find the remainder when the larger number is divided by the smaller one. This is because the GCD of two numbers also divides their remainder.
// GCD(a,b) = GCD(b, a % b) if b != 0  , if b == 0 GCD(a,b) = a


// Time Complexity analysis
// TC = O(log(min(a,b))   base of log is 2
// Why ?
// In each step we are reducing the larger number by at least half of its value
// Like if a > b then a becomes a % b which is less than b and if b > a then b becomes b % a which is less than a
// Reduces to half proof
// Let's say a%b  for b less than a leaves remainder r
// if r is greater than a/2
// b + r == a
// b < a/2, if so then b * 2 < a
// So this means there is some remainder r' such that r' = a - 2*b
// But this is contradiction to the fact that r is the remainder when a is divided by b because r' is less than b and r is greater than b/2 so r' is less than r which is not possible because r is the remainder when a is divided by b and r' is also a remainder when a is divided by b so there can not be two different remainders when a is divided by b
// So it a%b always reduces to at least half of a
// SO Time Complexity is O(log(min(a,b))   base of log is 2


public class GCD {
    public static void main(String agrs[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number : ");
        int a = sc.nextInt();
        System.out.print("Enter second number : ");
        int b = sc.nextInt();

        System.out.println("GCD of " + a + " and " + b + " is : " + gcdIterative(a, b));

    }

    // Recursive GCD

    public static int gcd(int a, int b){
        if(b == 0) return a;
        return gcd(b, a%b);
    }


    // Iterative GCD
    public static int gcdIterative(int a, int b){
        if(a < b){
            a = a^b;
            b = a^b;
            a = a^b;
        }

        while(b != 0){
            a = a%b;
            a = a^b;
            b = a^b;
            a = a^b;
        }

        return a;
    }
}
