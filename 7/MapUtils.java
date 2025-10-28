import java.util.*;

class MapUtils {
    public static <K, V> Map<V, Collection<K>> swapMap(Map<K, V> originalMap) {
        Map<V, Collection<K>> swappedMap = new HashMap<>();
        
        for (Map.Entry<K, V> entry : originalMap.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();
            
            // Если значение уже есть в новой карте, добавляем ключ в коллекцию
            if (swappedMap.containsKey(value)) {
                swappedMap.get(value).add(key);
            } else {
                // Создаем новую коллекцию для этого значения
                Collection<K> keys = new ArrayList<>();
                keys.add(key);
                swappedMap.put(value, keys);
            }
        }
        
        return swappedMap;
    }
    
    public static void main(String[] args) {
        // Тестирование метода
        Map<String, Integer> originalMap = new HashMap<>();
        originalMap.put("a", 1);
        originalMap.put("b", 2);
        originalMap.put("c", 1);
        originalMap.put("d", 3);
        originalMap.put("e", 2);
        
        System.out.println("Исходная Map: " + originalMap);
        
        Map<Integer, Collection<String>> swappedMap = swapMap(originalMap);
        System.out.println("Преобразованная Map: " + swappedMap);
    }
}