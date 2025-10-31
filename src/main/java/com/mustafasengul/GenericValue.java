import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class GenericValue {
    // 1️⃣ Generic Sınıf
    public static class ValueHolder<T> {
        private final T value;

        public ValueHolder(T value) {
            this.value = value;
        }

        public void printValue() {
            if (value instanceof String) {
                System.out.println("String değer: " + value);
            } else if (value instanceof Integer) {
                System.out.println("Integer değer: " + value);
            } else {
                System.out.println("Genel değer: " + value);
            }
        }
    }

    // 2️⃣ ve 3️⃣ Stream API ile Koşullu Arama (Type-safe versiyon)
    public static <T> T findFirstMatch(List<T> list, Predicate<T> condition, T defaultValue) {
        return list.stream()
                .filter(condition)
                .findFirst()
                .orElse(defaultValue);
    }

    public static void main(String[] args) {
        // --- Generic sınıf testleri ---
        ValueHolder<String> g1 = new ValueHolder<>("Merhaba");
        ValueHolder<Integer> g2 = new ValueHolder<>(42);
        ValueHolder<Double> g3 = new ValueHolder<>(3.14);

        g1.printValue(); // String değer: Merhaba
        g2.printValue(); // Integer değer: 42
        g3.printValue(); // Genel değer: 3.14

        // --- Stream API metodu testleri ---
        List<Integer> sayilar = Arrays.asList(5, 10, 15, 20, 25);

        // Artık tip güvenli, Integer döndürüyor
        Integer sonuc1 = findFirstMatch(sayilar, s -> s > 10, -1);
        System.out.println("Koşula uyan ilk değer: " + sonuc1); // 15

        Integer sonuc2 = findFirstMatch(sayilar, s -> s > 30, -1);
        System.out.println("Koşula uyan ilk değer: " + sonuc2); // -1
    }
}