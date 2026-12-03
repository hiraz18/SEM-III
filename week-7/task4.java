package hw16;

public class Week7_4_StringPalindrome {
    public static void main(String[] args) {
        String s = "racecar".toLowerCase();
        String rev = "";

        for (int i = s.length() - 1; i >= 0; i--) {
            rev = rev + s.charAt(i);
        }

        if (s.equals(rev)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a palindrome");
        }
    }
}
