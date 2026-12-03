package hw16;

public class Week7_4_StringPalindrome {
    public static void main(String[] args) {
        String s = "race car";
        String c = s.replaceAll("\\s+", "").toLowerCase();
        String rev = "";

        for (int i = c.length() - 1; i >= 0; i--) {
            rev = rev + c.charAt(i);
        }

        System.out.println("Cleaned: " + c);

        if (c.equals(rev)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a palindrome");
        }
    }
}
