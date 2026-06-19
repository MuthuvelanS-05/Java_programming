public class Frequency {
    public static void main(String[] args) {
        String str = "programming";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int count = 1;

            if (str.indexOf(ch) != i) {
                continue; // Skip already counted characters
            }

            for (int j = i + 1; j < str.length(); j++) {
                if (ch == str.charAt(j)) {
                    count++;
                }
            }

            System.out.println(ch + " : " + count);
        }
    }
}