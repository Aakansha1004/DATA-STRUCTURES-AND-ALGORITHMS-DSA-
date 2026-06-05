// recursion of a number n 
// class Recursion1 {
//     public static void Factorial_of_n(int n, int fact) {
//         if(n==0) {
//             System.out.println(fact);
//             return;
//         }

//         fact *= n;
//         Factorial_of_n(n-1,fact);

//     }
//     public static void main(String args[]) {
//         Factorial_of_n(5,1);
//     }
// }

// Print the fibonaaci sequences till the nth term.
class Recursion1 {
    public static void printFibonacci(int a, int b, int n) {
        if(n==0) {
            return;
        }
        System.out.println(a);
        printFibonacci(b, a+b , n-1);
    }
    public static void main (String args[]) {
        printFibonacci(0,1,5);
    }
}