public class CountCharacters {
    public static void main(String[] args) {
        String text = "Java is easy";
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) != ' ') {
                count++;
            }
        }

        System.out.println("Text: " + text);
        System.out.println("Characters excluding spaces: " + count);
    }
}
