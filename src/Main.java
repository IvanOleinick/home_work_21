import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee(1, "Ivan", "Google", 10000),
                new Employee(2, "Anna", "Amazon", 12000),
                new Employee(3, "Mike", "Google", 9000),
                new Employee(4, "Kate", "Microsoft", 15000)
        );

        EmployeeUtils.displayAverageMinMaxSalary(employees);

        System.out.println("---------------------------");


        EmployeeUtils.displayAverageSalary(employees, "Google");

        System.out.println("---------------------------");


        EmployeeUtils.displayEmployeesAvgSalary(employees);

        System.out.println("---------------------------");


        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        LotoUtils.displayShuffledArray(arr);
        System.out.println();

        System.out.println("---------------------------");

        LotoUtils.sportLoto(1, 49, 7);
    }
}
