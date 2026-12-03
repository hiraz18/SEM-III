package hw16;

public class Week7_5_FactorialRecursion {
    static long fact(int n) {
        if (n <= 1) return 1;
        return n * fact(n - 1);
    }

    public static void main(String[] args) {
        int n = 5;
        long r = fact(n);
        System.out.println("Factorial of " + n + " = " + r);
    }
}
