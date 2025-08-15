import java.util.HashSet;
import java.util.List;
import java.util.stream.Gatherer;

public class E_Parallel {
    public static void main(String[] args) {
        final var numbers = List.of(1, 2, 5, 3, 4, 5, 6, 7, 2);

        class Box {
            HashSet<Integer> set = new HashSet<>();
        }
        Gatherer<Integer, ?, Integer> distinctGatherer = Gatherer.of(
                Box::new,
                (box, element, _) -> {
                    box.set.add(element);
                    return true;
                },
                (box1, box2) -> {
                    box1.set.addAll(box2.set);
                    return box1;
                },
                (box, downstream) -> {
                    box.set.stream()
                            .allMatch(downstream::push);
                }
        );
        var result = numbers.stream()
                .parallel()
                .gather(distinctGatherer)
                .toList();

        System.out.println("result = " + result);
    }
}
