import java.time.DayOfWeek;
import java.util.List;

public class WorkSheet {

    // Имя сотрудника
    private final String name;

    private final List<DayOfWeek> workDays;

    public WorkSheet(String name, List<DayOfWeek> workDays) {
        this.name = name;
        this.workDays = workDays;
    }

    public String getName() {
        return name;
    }

    public List<DayOfWeek> getWorkDays() {
        return workDays;
    }
}