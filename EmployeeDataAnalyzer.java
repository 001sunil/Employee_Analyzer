import java.util.List;

public class EmployeeDataAnalyzer {

    public static void main(String[] args) {
        EmployeeManager employeeManager = new EmployeeManager();

        employeeManager.addEmployee(new Employee(1,"Ram", "Engineering", 10000));
        employeeManager.addEmployee(new Employee(2,"Sam", "Marketing", 1000));
        employeeManager.addEmployee(new Employee(3,"Hari", "Engineering", 80000));
        employeeManager.addEmployee(new Employee(4,"Bron", "HR", 70000));

        Thread processor1 = new EmployeeProcessor(employeeManager, 1);
        Thread processor2 = new EmployeeProcessor(employeeManager, 2);
        Thread processor3 = new EmployeeProcessor(employeeManager, 3);

        processor1.start();
        processor2.start();
        processor3.start();

        try{
            processor1.join();
            processor2.join();
            processor3.join();
        }
        catch(InterruptedException e){
            System.out.println("Error Waiting for thread Completion: "+ e.getMessage());
        }

        System.out.println("\n Employee with Salary >= 70000:");
        List<Employee> highEarners = employeeManager.filterEmployeeBySalary(70000.0);
        highEarners.forEach(System.out::println);

        System.out.println("\n Employees sorted by Salary:");
        List<Employee> sortedEmployees = employeeManager.sortEmployeesBySalary();
        sortedEmployees.forEach(System.out::println);
    }

}