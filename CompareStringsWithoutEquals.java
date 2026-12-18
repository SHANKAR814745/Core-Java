public class CompareStringsWithoutEquals {
    public static void main(String[] args) {
        String first = "Java";
        String second = "Java";
        boolean same = first.length() == second.length();

        if (same) {
            for (int i = 0; i < first.length(); i++) {
                if (first.charAt(i) != second.charAt(i)) {
                    same = false;
                    break;
                }
            }
        }

        System.out.println(same ? "Strings are equal." : "Strings are not equal.");
    }
}
