package hw16;

import java.util.Scanner;

public class Week7_3_ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        String rev = "";

        for (int i = s.length() - 1; i >= 0; i--) {
            rev = rev + s.charAt(i);
        }

        System.out.println("Original string: " + s);
        System.out.println("Reversed string: " + rev);

        sc.close();
    }
}
