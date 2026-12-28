import java.util.ArrayList;
import java.util.List;

public class GradesReversed {
    private String gradeStringToInt(String grade) {
        switch (grade) {
            case "Безупречно": {
                return "5";
            }
            case "Потрясающе": {
                return "4";
            }
            case "Восхитительно": {
                return "3";
            }
            case "Прекрасно": {
                return "2";
            }
            default:
                return "1";
        }
    }

    public String serializeGrades(String[] grades) {
        List<String> records = new ArrayList<>();
        for (String line : grades) {
            String[] parts = line.split(" ");
            records.add(String.join(",", parts[0].toLowerCase(), parts[1].toLowerCase(),
                    parts[2].toUpperCase(), gradeStringToInt(parts[4])));
        }
        return String.join(";", records);
    }
}
