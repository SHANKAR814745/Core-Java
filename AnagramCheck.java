public class AnagramCheck {
    public static void main(String[] args) {
        String first = "listen";
        String second = "silent";
        boolean anagram = true;

        if (first.length() != second.length()) {
            anagram = false;
        } else {
            boolean[] used = new boolean[second.length()];

            for (int i = 0; i < first.length(); i++) {
                boolean found = false;

                for (int j = 0; j < second.length(); j++) {
                    if (!used[j] && first.charAt(i) == second.charAt(j)) {
                        used[j] = true;
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    anagram = false;
                    break;
                }
            }
        }

        System.out.println(first + " and " + second +
                (anagram ? " are anagrams." : " are not anagrams."));
    }
}
