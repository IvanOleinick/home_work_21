import java.util.List;
import java.util.IntSummaryStatistics;

public class EmployeeUtils {

    public static void displayAverageMinMaxSalary(List<Employee> employees) {

        IntSummaryStatistics stats =
                employees.stream()
                        .mapToInt(e -> e.salary)
                        .summaryStatistics();

        System.out.println("Average salary: " + stats.getAverage());
        System.out.println("Min salary: " + stats.getMin());
        System.out.println("Max salary: " + stats.getMax());
    }


    public static void displayAverageSalary(List<Employee> employees, String company) {

        double avg =
                employees.stream()
                        .filter(e -> e.company.equals(company))
                        .mapToInt(e -> e.salary)
                        .average()
                        .orElse(0);

        System.out.println("Average salary in " + company + " = " + avg);
    }


    public static void displayEmployeesAvgSalary(List<Employee> employees) {

        double avg =
                employees.stream()
                        .mapToInt(e -> e.salary)
                        .average()
                        .orElse(0);

        employees.stream()
                .filter(e -> e.salary > avg)
                .map(e -> new EmployeeShortInfo(e.name, e.salary))
                .forEach(e -> System.out.println(e.name + " " + e.salary));
    }
}