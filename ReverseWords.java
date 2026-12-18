public class ReverseWords {
    public static void main(String[] args) {
        String text = "Java is easy";
        String word = "";
        String result = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            if (text.charAt(i) != ' ') {
                word = text.charAt(i) + word;
            } else if (!word.isEmpty()) {
                if (!result.isEmpty()) result += " ";
                result += word;
                word = "";
            }
        }

        if (!word.isEmpty()) {
            if (!result.isEmpty()) result += " ";
            result += word;
        }

        System.out.println("Original: " + text);
        System.out.println("Reversed words: " + result);
    }
}
