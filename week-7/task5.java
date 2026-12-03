package hw16;

public class Week7_5_FactorialRecursion {
    public static void main(String[] args) {
        int n = 5;
        long f = 1;

        for (int i = 1; i <= n; i++) {
            f = f * i;
        }

        System.out.println("Factorial of " + n + " = " + f);
    }
}
