import java.util.List;
import java.util.stream.Collectors;

public class StreamCollectionDemo {
    public static void main(String[] args) {

        List<String> names = List.of(
            "Asha", "Rahul", "Ananya", "Riya", "Mira"
        );

        List<String> namesStartingWithA = names.stream()
                .filter(name -> name.startsWith("A"))
                .sorted()
                .collect(Collectors.toList());

        System.out.println(namesStartingWithA);
    }
}