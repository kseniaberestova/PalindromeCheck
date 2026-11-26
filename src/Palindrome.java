public class Palindrome {
    public static boolean isPalindrome(String s) {
        String cleaned = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String reversed = new StringBuilder(cleaned).reverse().toString();
        return cleaned.equals(reversed);
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("No lemon, no melon" ));
        System.out.println(isPalindrome("12321"));
        System.out.println(isPalindrome(""));
        System.out.println(isPalindrome(".,!"));
    }
}
