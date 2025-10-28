import java.util.*;

class Human implements Comparable<Human> {
    private String fName;
    private String lName;
    private int age;
    
    public Human(String fName, String lName, int age) {
        this.fName = fName;
        this.lName = lName;
        this.age = age;
    }
    
    public String getfName() { return fName; }
    public String getlName() { return lName; }
    public int getAge() { return age; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Human human = (Human) obj;
        return age == human.age && 
               Objects.equals(fName, human.fName) && 
               Objects.equals(lName, human.lName);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(fName, lName, age);
    }
    
    @Override
    public int compareTo(Human o) {
        if (this.equals(o))
            return 0;
        int rez = fName.compareToIgnoreCase(o.getfName());
        if (rez != 0)
            return rez;
        rez = lName.compareToIgnoreCase(o.getlName());
        if (rez != 0)
            return rez;
        else
            return age - o.getAge();
    }
    
    @Override
    public String toString() {
        return fName + " " + lName + " (" + age + ")";
    }
}

class HumanComparatorByLName implements Comparator<Human> {
    @Override
    public int compare(Human h1, Human h2) {
        // Сравниваем только по фамилии, как и требуется в задании
        return h1.getlName().compareToIgnoreCase(h2.getlName());
    }
}

class HumanTest {
    public static void main(String[] args) {
        // Создаем ДВУХ человек для демонстрации сравнения
        Human human1 = new Human("Александр", "Староконь", 40);
        Human human2 = new Human("Олег", "Шматко", 30);
        
        // Демонстрация работы компаратора
        HumanComparatorByLName comparator = new HumanComparatorByLName();
        int result = comparator.compare(human1, human2);
        
        System.out.println("Сравнение двух людей по фамилии:");
        System.out.println("Человек 1: " + human1);
        System.out.println("Человек 2: " + human2);
        System.out.println("Результат сравнения: " + result);
        System.out.println("(отрицательное число - первый меньше, положительное - первый больше, 0 - равны)");
        
        // a) Коллекция на основе HashSet (с двумя людьми)
        Set<Human> s = new HashSet<>();
        s.add(human1);
        s.add(human2);
        System.out.println("\na) HashSet:");
        for (Human h : s) {
            System.out.println(h);
        }
        
        // b) Коллекция LinkedHashSet на основе существующей коллекции s
        Set<Human> linkedHashSet = new LinkedHashSet<>(s);
        System.out.println("\nb) LinkedHashSet:");
        for (Human h : linkedHashSet) {
            System.out.println(h);
        }
        
        // c) Коллекция TreeSet на основе существующей коллекции s
        Set<Human> treeSet = new TreeSet<>(s);
        System.out.println("\nc) TreeSet (сортировка по Comparable):");
        for (Human h : treeSet) {
            System.out.println(h);
        }
        
        // d) Пустая коллекция TreeSet с компаратором HumanComparatorByLName
        Set<Human> treeSetByLName = new TreeSet<>(new HumanComparatorByLName());
        treeSetByLName.addAll(s);
        System.out.println("\nd) TreeSet с компаратором по фамилии:");
        for (Human h : treeSetByLName) {
            System.out.println(h);
        }
        
        // e) Пустая коллекция TreeSet с анонимным компаратором по возрасту
        Set<Human> treeSetByAge = new TreeSet<>(new Comparator<Human>() {
            @Override
            public int compare(Human h1, Human h2) {
                return Integer.compare(h1.getAge(), h2.getAge());
            }
        });
        treeSetByAge.addAll(s);
        System.out.println("\ne) TreeSet с анонимным компаратором по возрасту:");
        for (Human h : treeSetByAge) {
            System.out.println(h);
        }
    }
}