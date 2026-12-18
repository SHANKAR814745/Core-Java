public class FirstNonRepeatedCharacter {
    public static void main(String[] args) {
        String text = "swiss";
        char answer = '\0';

        for (int i = 0; i < text.length(); i++) {
            int count = 0;

            for (int j = 0; j < text.length(); j++) {
                if (text.charAt(i) == text.charAt(j)) count++;
            }

            if (count == 1) {
                answer = text.charAt(i);
                break;
            }
        }

        if (answer == '\0') {
            System.out.println("No non-repeated character found.");
        } else {
            System.out.println("First non-repeated character: " + answer);
        }
    }
}
