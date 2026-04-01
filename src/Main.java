
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        Employee alice = new Employee(1, "Alice", 95000, true, "IT", 30);
        Employee bob = new Employee(2, "Bob", 82000, false, "HR", 35);
        Employee carol = new Employee(3, "Carol", 110000, true, "IT", 28);
        Employee dave = new Employee(4, "Dave", 78000, true, "Finance", 40);
        Employee eve = new Employee(5, "Eve", 120000, true, "IT", 32);
        Employee frank = new Employee(6, "Frank", 95000, true, "HR", 45);
        Employee alice2 = new Employee(7, "Alice", 60000, false, "Finance", 27);
        Employee grace = new Employee(8, "Grace", 110000, true, "Finance", 38);
        Employee hank = new Employee(9, "Hank", 55000, false, "IT", 29);
        Employee ivy = new Employee(10, "Ivy", 130000, true, "HR", 33);

        List<Employee> employees = new ArrayList<>();
        employees.add(alice);
        employees.add(bob);
        employees.add(carol);
        employees.add(dave);
        employees.add(eve);
        employees.add(frank);
        employees.add(alice2);
        employees.add(grace);
        employees.add(hank);
        employees.add(ivy);


        //1. Find all active employees with salary > 90,000.
        List<Employee> emp = employees.stream()
                .filter(x -> x.getSalary() > 90000 &&  x.isActive())
                .collect(Collectors.toList());

        //2. Get a list of all employee names (only names, not full objects).
        List<String> names = employees.stream()
                .map(name -> name.getName())
                .collect(Collectors.toList());
        //OR more cleaner
        List<String> names1 = employees.stream()
                .map(Employee::getName)
                .collect(Collectors.toList());

        //3. Find the employee with the highest salary.
        Employee maxSalaryEmployee = employees.stream()
                .max(Comparator.comparing(Employee::getSalary))
                .orElseThrow(() -> new RuntimeException("No Employees found"));

        // 4. Count the number of inactive employees.
        long count = employees.stream()
                .filter(x -> !x.isActive())
                .count();

        //5. Check if any employee has salary above 1,50,000.
        boolean check = employees.stream()
                .anyMatch(x -> x.getSalary() > 150000);

        //6. Check if all employees are active.
        boolean check2 = employees.stream()
                .allMatch(x -> x.isActive());
        //OR
        boolean checkk2 = employees.stream()
                .allMatch(Employee::isActive);


        //7. Group employees by their active status (Map<Boolean, List<Employee>>).
        Map<Boolean, List<Employee>> map = employees.stream()
                .collect(Collectors.groupingBy(Employee::isActive));

        //8. Find the average salary of all active employees.
        double avg = employees.stream()
                .filter(Employee::isActive)
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);

        //9. Get the top 3 highest paid active employees sorted by salary descending.

        List<Employee> list111 = employees.stream()
                .filter(Employee::isActive)
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .limit(3)
                .collect(Collectors.toList());

        //10. Partition employees into two groups — salary above and below 90,000.
        Map<Boolean, List<Employee>> mapp = employees.stream()
                .collect(Collectors.partitioningBy(x -> x.getSalary() > 90000));

        //11. Find the second highest salary among active employees.
        Employee emppp = employees.stream()
                .filter(Employee::isActive)
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .collect(Collectors.toList())
                .get(1); //index 1 = second highest

        //OR
        Employee eemp = employees.stream()
                .filter(Employee::isActive)
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .skip(1)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No employee found"));

        //12. Get a comma-separated string of all active employee names.
        String commaName = employees.stream()
                .filter(Employee::isActive)
                .map(Employee::getName)
                .collect(Collectors.joining(","));

        //13. Find employees whose name starts with 'A', sorted alphabetically.
        List<Employee> lissssssst = employees.stream()
                .filter(x -> x.getName().startsWith("A"))
                .sorted(Comparator.comparing(Employee::getName))
                .collect(Collectors.toList());

        //14. Get a Map<Integer, Employee> — mapping employee ID to Employee object.
        Map<Integer, Employee> mamap = employees.stream()
                .collect(Collectors.toMap(Employee::getId, x -> x));
        //OR
        Map<Integer, Employee> mmmaap = employees.stream()
                .collect(Collectors.toMap(Employee::getId, Function.identity()));




        // ===== DEPARTMENTS =====
        Department it = new Department(1, "IT", "New York", List.of(alice, carol, eve, hank));
        Department hr = new Department(2, "HR", "Chicago", List.of(bob, frank, ivy));
        Department finance = new Department(3, "Finance", "Houston", List.of(dave, alice2, grace));

        List<Department> departments = new ArrayList<>();
        departments.add(it);
        departments.add(hr);
        departments.add(finance);


        //15. Given a list of departments, each containing a list of employees —
        //    flatMap all employees into a single list and find the highest paid one.
        Employee highestPaid = departments.stream()
                .flatMap(x -> x.getEmployees().stream())
                .max(Comparator.comparing(Employee::getSalary))
                .orElseThrow(() -> new RuntimeException("No employees found"));

        //16. Find the total salary of top 5 active employees.
        double sal = employees.stream()
                .filter(Employee::isActive)
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .limit(5)
                .mapToDouble(Employee::getSalary)
                .sum();

        //17. Group employees by name length and find the richest employee in each group.
        Map<Integer, Optional<Employee>> m6ap = employees.stream()
                .collect(Collectors.groupingBy(
                        x -> x.getName().length(),
                        Collectors.maxBy(Comparator.comparing(Employee::getSalary))
                ));
        //OR
        Map<Integer, Employee> ma1map = employees.stream()
                .collect(Collectors.groupingBy(
                        x -> x.getName().length(),
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparing(Employee::getSalary)),
                                Optional::get
                        )
                ));

        //18. Find employees who have duplicate salaries.
        List<Employee> lisst = employees.stream()
                .filter(x -> employees.stream()
                        .filter(y -> y.getSalary() == x.getSalary())
                        .count() > 1)
                .collect(Collectors.toList());




        //19. Without using distinct(), remove duplicate employees by ID using streams.
        List<Employee> liissst = employees.stream()
                .filter(x -> employees.stream()
                        .filter(y -> y.getSalary() == x.getSalary())
                        .count() > 1)
                .collect(Collectors.toList());



        //20. Compare performance: parallel stream vs sequential stream
        // — write both versions for summing salaries of 1 million employees.
        // When would you avoid parallel streams?

        // ===== GENERATE 1 MILLION EMPLOYEES =====
        List<Employee> millionEmployees = new ArrayList<>();
        for (int i = 1; i <= 1000000; i++) {
            millionEmployees.add(new Employee(i, "Emp" + i, i * 10.0, true, "IT", 25));
        }


// ===== SEQUENTIAL STREAM =====
        long start1 = System.currentTimeMillis();

        double sequentialSum = millionEmployees.stream()
                .mapToDouble(Employee::getSalary)
                .sum();

        long end1 = System.currentTimeMillis();
        System.out.println("Sequential Sum  : " + sequentialSum);
        System.out.println("Sequential Time : " + (end1 - start1) + "ms");


// ===== PARALLEL STREAM =====
        long start2 = System.currentTimeMillis();

        double parallelSum = millionEmployees.parallelStream()
                .mapToDouble(Employee::getSalary)
                .sum();

        long end2 = System.currentTimeMillis();
        System.out.println("Parallel Sum    : " + parallelSum);
        System.out.println("Parallel Time   : " + (end2 - start2) + "ms");

        /**
         *

         Sequential Sum  : 5000005000000.0
         Sequential Time : 120ms

         Parallel Sum    : 5000005000000.0
         Parallel Time   : 40ms
         */

        /**
         * 1. Find all active employees with salary > 90,000.
         * 2. Get a list of all employee names (only names, not full objects).
         * 3. Find the employee with the highest salary.
         * 4. Count the number of inactive employees.
         * 5. Check if any employee has salary above 1,50,000.
         * 6. Check if all employees are active.
         *
         * 🔴 Advanced (Core Interview Questions)
         * 7. Group employees by their active status (Map<Boolean, List<Employee>>).
         * 8. Find the average salary of all active employees.
         * 9. Get the top 3 highest paid active employees sorted by salary descending.
         * 10. Partition employees into two groups — salary above and below 90,000.
         * 11. Find the second highest salary among active employees.
         * 12. Get a comma-separated string of all active employee names.
         * 13. Find employees whose name starts with 'A', sorted alphabetically.
         * 14. Get a Map<Integer, Employee> — mapping employee ID to Employee object.
         *
         * 🔴🔴 Expert Level (8 YOE Expected)
         * 15. Given a list of departments, each containing a list of employees — flatMap all employees into a single list and find the highest paid one.
         * 16. Find the total salary of top 5 active employees.
         * 17. Group employees by name length and find the richest employee in each group.
         * 18. Find employees who have duplicate salaries.
         * 19. Without using distinct(), remove duplicate employees by ID using streams.
         */

        //1. Find all active employees with salary > 90,000.
        List<Employee> list12 = employees.stream()
                .filter(x -> x.getSalary() > 900000 && x.isActive())
                .collect(Collectors.toList());

        //2.2. Get a list of all employee names (only names, not full objects).
        List<String> namesss = employees.stream()
                .map(Employee::getName)
                .collect(Collectors.toList());


        // 3. Find the employee with the highest salary.
        Optional<Employee> emmmmp = employees.stream()
                .max(Comparator.comparing(Employee::getSalary));

        // 4. Count the number of inactive employees.
        Long countt = employees.stream()
                .filter(x -> !x.isActive()).count();

        // 5. Check if any employee has salary above 1,50,000.
        boolean checkkk = employees.stream()
                .anyMatch(x -> x.getSalary() > 150000);

        // 6. Check if all employees are active.
        boolean cheeeck = employees.stream()
                .allMatch(x -> x.isActive());

        //7. Group employees by their active status (Map<Boolean, List<Employee>>).
        Map<Boolean, List<Employee>> mmmmaaaappp = employees.stream()
                .collect(Collectors.groupingBy(x -> x.isActive()));

        //8. Find the average salary of all active employees.
        double avveerrage = employees.stream()
                .filter(x -> x.isActive())
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);

        //9. Get the top 3 highest paid active employees sorted by salary descending.
        List<Employee> liissttt = employees.stream()
                .filter(x -> x.isActive())
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .limit(3)
                .collect(Collectors.toList());

        //10. Partition employees into two groups — salary above and below 90,000.
        Map<Boolean, List<Employee>> partition = employees.stream()
                .collect(Collectors.partitioningBy(x -> x.getSalary() > 90000));

        //11. Find the second highest salary among active employees.
        Double secondHigest = employees.stream()
                .filter(x -> x.isActive())
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .map(Employee::getSalary)
                .collect(Collectors.toList())
                .get(1);

        //14. Get a Map<Integer, Employee> — mapping employee ID to Employee object.
        Map<Integer, Employee> maaaaaaaap = employees.stream()
                .collect(Collectors.toMap(Employee::getId, Function.identity()));

/**
 🟡 Intermediate
       // 1. Find all employees whose age is between 30 and 40.
       // 2. Find the youngest active employee.
        //3. Get a list of distinct departments from employee list.
        //4. Find total number of employees in each department. Map<String, Long>
        //5. Find the average age of inactive employees.

//🔴 Advanced
        //6. Find the highest paid employee in each department. Map<String, Employee>
        //7. Get a list of employees sorted first by department, then by salary descending.
        //8. Find departments that have more than 2 active employees.
        9. Find the employee with the lowest salary in each department.
        10. Check if every department has at least one active employee.

🔴🔴 Expert
        11. From departments list, get all unique employee names across all departments using flatMap.
        12. Find the department with the highest average salary.
        13. Swap inactive employees — replace their salary with 0.0 and return updated list.
        14. Find departments where all employees are active.
        15. From departments list, find the top 2 highest paid employees from each department.
*/


        //1. Find all employees whose age is between 30 and 40.

        List<Employee> lst = employees.stream()
                .filter(x -> x.getAge() >= 30 && x.getAge()<= 40)
                .collect(Collectors.toList());

        // 2. Find the youngest active employee.
        Employee em = employees.stream()
                .filter(Employee::isActive)
                .sorted(Comparator.comparing(Employee::getAge))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No such employee found"));
                            //OR
        Employee em1 = employees.stream()
                .filter(Employee::isActive)
                .min(Comparator.comparing(Employee::getAge))
                .orElseThrow(() -> new RuntimeException("No such employee found"));

        //3. Get a list of distinct departments from employee list.
        List<String> distinctDepartments = departments.stream()
                .map(Department::getDeptName)
                .distinct()
                .collect(Collectors.toList());

        //4. Find total number of employees in each department. Map<String, Long>
        Map<String, Long> maammmmap = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));


        //5. Find the average age of inactive employees.
        double avgAge = employees.stream()
                .filter(x -> !x.isActive())
                .mapToInt(Employee::getAge)
                .average()
                .orElse(0.0);

        //6. Find the highest paid employee in each department. Map<String, Employee>
        Map<String, Optional<Employee>> map23 = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.maxBy(Comparator.comparing(Employee::getSalary))
                ));


    }
}