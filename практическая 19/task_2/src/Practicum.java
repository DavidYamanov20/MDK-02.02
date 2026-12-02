import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Practicum {

    public static void main(String[] args) throws IOException {
        Map<String, Integer> frequencyMap = new HashMap<>();

        FileReader reader = new FileReader("result.txt");
        BufferedReader br = new BufferedReader(reader);

        // читаем файл построчно и сразу обновляем frequencyMap
        while (br.ready()) {
            String line = br.readLine();
            if (frequencyMap.containsKey(line)) {
                frequencyMap.put(line, frequencyMap.get(line) + 1);
            } else {
                frequencyMap.put(line, 1);
            }
        }

        // выводим результат
        for (Map.Entry<String, Integer> entry : frequencyMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        br.close();
        reader.close();
    }
}
