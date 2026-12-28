public class PoemFixer {
    public String[] readPoem() {
        return new String[]{
            "   Это кто там ложку «ложит»?",
                    "",
                    "   ",
                    "Знай, такого быть не может!",
                    "  Ложку мы на стол кладём,  ",
                    "",
                    "А тебя – к обеду ждём."
        };
    }

    public String fixPoem(String[] poem) {
        StringBuilder result = new StringBuilder();
        for (String line : poem) {
            if (!line.isBlank()) {
                if (result.length() > 0) {
                    result.append('\n');
                }
                result.append(line.strip());
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        PoemFixer poemFixer = new PoemFixer();
        String[] poem = poemFixer.readPoem();
        String poemAsString = poemFixer.fixPoem(poem);
        System.out.println(poemAsString);
    }
}
