public class FindRepeats {

    int numberOfRepeats(String text, String substring) {
        int count = 0;
        StringBuilder sb = new StringBuilder(text);
        while (true) {
            int index = sb.indexOf(substring);
            if (index == -1) {
                break;
            }
            sb.delete(0, index + substring.length());
            count++;
        }
        return count;
    }
}
