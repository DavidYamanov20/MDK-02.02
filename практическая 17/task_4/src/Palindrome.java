public class Palindrome {

    public boolean isPalindromeWord(String str) {
        if (str == null) {
            return false;
        }

        StringBuilder sb = new StringBuilder(str);
        String reversed = sb.reverse().toString();
        return str.equals(reversed);
    }

    public static void main(String[] args) {
        Palindrome checker = new Palindrome();

        // Тестовые примеры
        String[] tests = {
                "казак",
                "комок",
                "привет",
                "шалаш",
                "дом",
                "",          // пустая строка — технически читается одинаково
                null         // проверка на null
        };

        for (String test : tests) {
            boolean result;
            String displayStr = (test == null) ? "null" : "\"" + test + "\"";

            if (test == null) {
                result = checker.isPalindromeWord(test);
            } else {
                result = checker.isPalindromeWord(test);
            }

            System.out.println(displayStr + " -> " + result);
        }
    }
}
