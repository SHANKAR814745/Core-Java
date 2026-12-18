public class RemoveDuplicateCharacters {
    public static void main(String[] args) {
        String text = "programming";
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            boolean found = false;

            for (int j = 0; j < result.length(); j++) {
                if (result.charAt(j) == current) {
                    found = true;
                    break;
                }
            }

            if (!found) result += current;
        }

        System.out.println("Original: " + text);
        System.out.println("Without duplicate characters: " + result);
    }
}
