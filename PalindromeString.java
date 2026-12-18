public class PalindromeString {
    public static void main(String[] args) {
        String text = "madam";
        boolean palindrome = true;

        for (int i = 0; i < text.length() / 2; i++) {
            if (text.charAt(i) != text.charAt(text.length() - 1 - i)) {
                palindrome = false;
                break;
            }
        }

        System.out.println(text + (palindrome ? " is a palindrome." : " is not a palindrome."));
    }
}
