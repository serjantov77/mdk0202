public class Palindrome {
    public boolean isPalindromeWord(String str) {
        return str.equals(new StringBuilder(str).reverse().toString());
    }
}
