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

    // grades - массив строк вида "Имя Фамилия предмет — Оценка"
    public String serializeGrades(String[] grades) {
        List<String> result = new ArrayList<>();

        for (String line : grades) {
            String[] parts = line.split(" ");
            String name = parts[0];
            String surname = parts[1];
            String subject = parts[2].toLowerCase();
            String grade = gradeStringToInt(parts[4]);
            result.add(String.join(",", name, surname, subject, grade));
        }

        return String.join(";", result);
    }

    public static void main(String[] args) {
        GradesReversed gradesReversed = new GradesReversed();
        String[] grades = {
                "Вероника Чехова физика — Безупречно",
                "Анна Строкова математика — Потрясающе",
                "Иван Петров геометрия — Безупречно"
        };
        System.out.println(gradesReversed.serializeGrades(grades));
    }
}
