public class ReverseEachWord {
    public static void main(String[] args) {
        String text = "Java is easy";
        String result = "";
        String word = "";

        for (int i = 0; i <= text.length(); i++) {
            if (i < text.length() && text.charAt(i) != ' ') {
                word = text.charAt(i) + word;
            } else {
                result += word;
                if (i < text.length()) result += " ";
                word = "";
            }
        }

        System.out.println("Original: " + text);
        System.out.println("Each word reversed: " + result);
    }
}
