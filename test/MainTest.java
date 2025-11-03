import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    private List<Programmer> input;

    @BeforeEach
    void setData() {
        List<Task> tasks1 = List.of(
                new Task(2255, "task01", Status.OPEN, 12),
                new Task(1548, "task02", Status.OPEN, 15),
                new Task(1249, "task03", Status.IN_PROGRESS, 17),
                new Task(1025, "task04", Status.COMPLETED, 21),
                new Task(245, "task05", Status.COMPLETED, 25)
        );

        List<Task> tasks2 = List.of(
                new Task(1506, "task11", Status.IN_PROGRESS, 14),
                new Task(1222, "task12", Status.OPEN, 15),
                new Task(8566, "task13", Status.CANCELLED, 10),
                new Task(1748, "task14", Status.COMPLETED, 25),
                new Task(8599, "task15", Status.CANCELLED, 12),
                new Task(1422, "task16", Status.OPEN, 20),
                new Task(1423, "task17", Status.OPEN, 20)
        );

        List<Task> tasks3 = List.of(
                new Task(1123, "task21", Status.COMPLETED, 12),
                new Task(9867, "task22", Status.IN_PROGRESS, 15),
                new Task(665, "task23", Status.IN_PROGRESS, 17),
                new Task(544, "task24", Status.OPEN, 21),
                new Task(1233, "task25", Status.OPEN, 25),
                new Task(130, "task26", Status.CANCELLED, 25)
        );

        List<Task> tasks4 = List.of(
                new Task(1355, "task31", Status.IN_PROGRESS, 18),
                new Task(2596, "task32", Status.IN_PROGRESS, 15)
        );

        List<Task> tasks5 = List.of(
                new Task(22, "task41", Status.CANCELLED, 25),
                new Task(23, "task42", Status.CANCELLED, 45),
                new Task(24, "task43", Status.CANCELLED, 55)
        );

        input = List.of(
                new Programmer("Jack", "Miami", tasks1),
                new Programmer("John", "Orlando", tasks2),
                new Programmer("Lena", "Tampa", tasks3),
                new Programmer("Mike", "Fort Lauderdale", tasks4),
                new Programmer("Nick", "Key West", tasks5)
        );
    }


    @Test
    void shouldGetMapNameCountTasks_whenCorrectInput() {
        Map<String, Integer> actual = Main.getMapNameCountTasks(input);
        Map<String, Integer> expected = Map.of(
                "Jack", 5,
                "John", 7,
                "Lena", 6,
                "Mike", 2,
                "Nick", 3
        );

        assertAll(
                () -> assertEquals(expected, actual),
                () -> assertEquals(5, actual.size())
        );
    }

    @Test
    void shouldGetMapNumberTask_whenCorrectInput() {
        Map<Integer, Task> actual = Main.getMapNumberTask(input);
        Map<Integer, Task> expected = new HashMap<>();
        expected.put(2255, new Task(2255, "task01", Status.OPEN, 12));
        expected.put(1548, new Task(1548, "task02", Status.OPEN, 15));
        expected.put(1249, new Task(1249, "task03", Status.IN_PROGRESS, 17));
        expected.put(1025, new Task(1025, "task04", Status.COMPLETED, 21));
        expected.put(245, new Task(245, "task05", Status.COMPLETED, 25));
        expected.put(1506, new Task(1506, "task11", Status.IN_PROGRESS, 14));
        expected.put(1222, new Task(1222, "task12", Status.OPEN, 15));
        expected.put(8566, new Task(8566, "task13", Status.CANCELLED, 10));
        expected.put(1748, new Task(1748, "task14", Status.COMPLETED, 25));
        expected.put(8599, new Task(8599, "task15", Status.CANCELLED, 12));
        expected.put(1422, new Task(1422, "task16", Status.OPEN, 20));
        expected.put(1423, new Task(1423, "task17", Status.OPEN, 20));
        expected.put(1123, new Task(1123, "task21", Status.COMPLETED, 12));
        expected.put(9867, new Task(9867, "task22", Status.IN_PROGRESS, 15));
        expected.put(665, new Task(665, "task23", Status.IN_PROGRESS, 17));
        expected.put(544, new Task(544, "task24", Status.OPEN, 21));
        expected.put(1233, new Task(1233, "task25", Status.OPEN, 25));
        expected.put(130, new Task(130, "task26", Status.CANCELLED, 25));
        expected.put(1355, new Task(1355, "task31", Status.IN_PROGRESS, 18));
        expected.put(2596, new Task(2596, "task32", Status.IN_PROGRESS, 15));
        expected.put(22, new Task(22, "task41", Status.CANCELLED, 25));
        expected.put(23, new Task(23, "task42", Status.CANCELLED, 45));
        expected.put(24, new Task(24, "task43", Status.CANCELLED, 55));

        assertAll(
                () -> assertEquals(expected, actual),
                () -> assertEquals(23, actual.size())
        );
    }

    @Test
    void shouldGetMapStatusTasks_whenCorrectInput() {
        Map<String, List<Task>> actual = Main.getMapStatusTasks(input);
        Map<String, List<Task>> expected = new HashMap<>();
        expected.put(
                Status.OPEN.toString(), List.of(
                        new Task(2255, "task01", Status.OPEN, 12),
                        new Task(1548, "task02", Status.OPEN, 15),
                        new Task(1222, "task12", Status.OPEN, 15),
                        new Task(1422, "task16", Status.OPEN, 20),
                        new Task(1423, "task17", Status.OPEN, 20),
                        new Task(544, "task24", Status.OPEN, 21),
                        new Task(1233, "task25", Status.OPEN, 25)
                )
        );
        expected.put(
                Status.IN_PROGRESS.toString(), List.of(
                        new Task(1249, "task03", Status.IN_PROGRESS, 17),
                        new Task(1506, "task11", Status.IN_PROGRESS, 14),
                        new Task(9867, "task22", Status.IN_PROGRESS, 15),
                        new Task(665, "task23", Status.IN_PROGRESS, 17),
                        new Task(1355, "task31", Status.IN_PROGRESS, 18),
                        new Task(2596, "task32", Status.IN_PROGRESS, 15)
                )
        );
        expected.put(
                Status.COMPLETED.toString(), List.of(
                        new Task(1025, "task04", Status.COMPLETED, 21),
                        new Task(245, "task05", Status.COMPLETED, 25),
                        new Task(1748, "task14", Status.COMPLETED, 25),
                        new Task(1123, "task21", Status.COMPLETED, 12)
                )
        );
        expected.put(
                Status.CANCELLED.toString(), List.of(
                        new Task(8566, "task13", Status.CANCELLED, 10),
                        new Task(8599, "task15", Status.CANCELLED, 12),
                        new Task(130, "task26", Status.CANCELLED, 25),
                        new Task(22, "task41", Status.CANCELLED, 25),
                        new Task(23, "task42", Status.CANCELLED, 45),
                        new Task(24, "task43", Status.CANCELLED, 55)
                )
        );

        assertAll(
                () -> assertEquals(expected, actual),
                () -> assertEquals(4, actual.size())
        );
    }
}