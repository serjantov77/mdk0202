import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Practicum {
    public static void main(String[] args) throws IOException {
        Map<String, Integer> frequencyMap = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader("result.txt"))) {
            while (br.ready()) {
                String choice = br.readLine();
                frequencyMap.put(choice, frequencyMap.getOrDefault(choice, 0) + 1);
            }
        }

        for (String choice : new String[]{"A", "B", "C", "D"}) {
            System.out.println(choice + ": " + frequencyMap.getOrDefault(choice, 0));
        }
    }
}
