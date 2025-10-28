import java.util.*;

class WordFrequency {
    public static void main(String[] args) {
        // Заданная строка с текстом на английском языке
        String text = "Crazy Fredrick bought many very exquisite opal jewels";
        
        // Разделяем строку на слова, учитывая регистр букв
        String[] words = text.split("\\s+");
        
        // Используем HashMap для подсчета частоты
        Map<String, Integer> frequencyMap = new HashMap<>();
        
        for (String word : words) {
            if (!word.isEmpty()) {
                frequencyMap.put(word, frequencyMap.getOrDefault(word, 0) + 1);
            }
        }
        
        // Выводим результат
        System.out.println("Исходная фраза: \"" + text + "\"");
        System.out.println("\nЧастота встречаемости слов (регистр учитывается):");
        for (Map.Entry<String, Integer> entry : frequencyMap.entrySet()) {
            System.out.println("'" + entry.getKey() + "': " + entry.getValue() + " раз(а)");
        }
        
        // Дополнительно: вывод различных слов
        System.out.println("\nРазличные слова: " + frequencyMap.keySet());
    }
}