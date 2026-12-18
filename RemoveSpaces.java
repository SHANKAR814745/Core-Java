public class RemoveSpaces {
    public static void main(String[] args) {
        String text = "Java is easy";
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) != ' ') {
                result += text.charAt(i);
            }
        }

        System.out.println("Original: " + text);
        System.out.println("Without spaces: " + result);
    }
}
