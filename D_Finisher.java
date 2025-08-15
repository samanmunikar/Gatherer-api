import java.util.List;
import java.util.TreeSet;
import java.util.stream.Gatherer;

public class D_Finisher {
    public static void main(String[] args) {
        var strings = List.of("one", "two", "three", "four", "five");

        Gatherer<String, ?, String> mappingGatherer =
                Gatherer.of(
                        (_, element, downstream) -> downstream.push(element.toUpperCase()),
                        (_, downstream) -> downstream.push("DONE")
                );

        var result = strings.stream()
                .gather(mappingGatherer)
                .toList();

        class Box {
            TreeSet<String> set = new TreeSet<>();
        }
        // sorting
        Gatherer<String, ?, String> sortingGatherer = Gatherer.ofSequential(
                Box::new,
                (box, element, downstream) -> {
                    box.set.add(element);
                    return true;
                },
                (box, downstream) -> {
                    box.set.stream()
//                    .takeWhile(_ -> !downstream.isRejecting())
//                            .forEach(downstream::push);
                    .allMatch(downstream::push);
                }
        );

        result = strings.stream()
                        .gather(sortingGatherer)
                .limit(3L)
                                .toList();

        System.out.println("result = " + result);
    }
}
