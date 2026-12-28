public class FindRepeats {
    int numberOfRepeats(String text, String substring) {
        if (substring.isEmpty()) {
            return 0;
        }
        int count = 0;
        while (text.contains(substring)) {
            count++;
            text = text.substring(text.indexOf(substring) + substring.length());
        }
        return count;
    }
}
