public class CountWords {
    public static void main(String[] args) {
        String text = "Java is easy to learn";
        int words = 0;
        boolean insideWord = false;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) != ' ' && !insideWord) {
                words++;
                insideWord = true;
            } else if (text.charAt(i) == ' ') {
                insideWord = false;
            }
        }

        System.out.println("Text: " + text);
        System.out.println("Word count: " + words);
    }
}
