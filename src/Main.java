import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

    }

    public static Map<String, Integer> getMapNameCountTasks(List<Programmer> input) {
        return input.stream()
                .collect(Collectors.toMap(Programmer::getName, p -> p.getTasks().size()));
    }

    public static Map<Integer, Task> getMapNumberTask(List<Programmer> input) {
        return input.stream()
                .flatMap(p -> p.getTasks().stream())
                .collect(Collectors.toMap(Task::getNumber, Function.identity()));
    }

    public static Map<String, List<Task>> getMapStatusTasks(List<Programmer> input) {
        return input.stream()
                .flatMap(p -> p.getTasks().stream())
                .collect(Collectors.groupingBy(t -> t.getStatus().toString()));
    }
}
