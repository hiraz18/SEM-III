package hw16;

public class Week7_6_FibonacciWithWithoutRecursion {
    public static void main(String[] args) {
        int n = 10;
        int a = 0, b = 1;

        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int c = a + b;
            a = b;
            b = c;
        }
    }
}


package hw16;

public class Week7_6_FibonacciWithWithoutRecursion {
    static int fib(int n) {
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        int n = 10;

        for (int i = 0; i < n; i++) {
            System.out.print(fib(i) + " ");
        }
    }
}
