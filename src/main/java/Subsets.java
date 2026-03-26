public class Subsets {
        static void generate(String str, String curr, int i) {
            if (i == str.length()) {
                System.out.println(curr);
                return;
            }
            generate(str, curr + str.charAt(i), i + 1);
            generate(str, curr, i + 1);
        }
        public static void main(String[] args) {
            generate("abc", "", 0);
        }
    }
