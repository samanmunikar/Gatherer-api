import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Gatherer;

public class B_InternalMutableState {
    public static void main(String[] args) {
        final var numbers = List.of(1, 2, 3, 4, 5, 6, 7, 2);

        class Gate {
            boolean open = false;
        }
        Predicate<Integer> criteria = i -> i >= 3;
        final Gatherer<Integer, ?, Integer> dropWhile = Gatherer.ofSequential(
                Gate::new,
                (gate, element, downstream) -> {
                    if (gate.open) {
                        return downstream.push(element);
                    } else if (criteria.test(element)) {
                        gate.open = true;
                        return downstream.push(element);
                    } else {
                        return true;
                    }
                }
        );
        var result = numbers.stream()
                .gather(dropWhile)
                .toList();

        System.out.println("result = " + result);
    }
}
