import java.util.Objects;

public class Task {
    private int number;
    private String description;
    private Status status;
    private int daysInProcessing;

    public Task(int number, String description, Status status, int daysInProcessing) {
        this.number = number;
        this.description = description;
        this.status = status;
        this.daysInProcessing = daysInProcessing;
    }

    public int getNumber() {
        return number;
    }

    public String getDescription() {
        return description;
    }

    public Status getStatus() {
        return status;
    }

    public int getDaysInProcessing() {
        return daysInProcessing;
    }

    @Override
    public String toString() {
        return String.format("Task #%d (%s), status: %s, days: %d", number, description, status, daysInProcessing);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return number == task.number && Objects.equals(description, task.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number, description);
    }
}
