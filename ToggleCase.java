public class ToggleCase {
    public static void main(String[] args) {
        String text = "JaVa Developer";
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                result += (char) (ch - 32);
            } else if (ch >= 'A' && ch <= 'Z') {
                result += (char) (ch + 32);
            } else {
                result += ch;
            }
        }

        System.out.println("Original: " + text);
        System.out.println("Toggle case: " + result);
    }
}
