
import java.util.List;
import java.util.Objects;

public class Employee {

    private int id;
    private String name;
    private double salary;
    private boolean isActive;
    private String department;
    private int age;

    // No-arg Constructor
    public Employee() {}

    // All-arg Constructor



    public Employee(int id, String name, double salary, boolean isActive, String department, int age) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.isActive = isActive;
        this.department = department;
        this.age = age;
    }

    // Getters
    public int getId()           { return id; }
    public String getName()      { return name; }
    public double getSalary()    { return salary; }
    public boolean isActive()    { return isActive; }
    public String getDepartment(){ return department; }
    public int getAge()          { return age; }

    // Setters
    public void setId(int id)                  { this.id = id; }
    public void setName(String name)           { this.name = name; }
    public void setSalary(double salary)       { this.salary = salary; }
    public void setActive(boolean isActive)    { this.isActive = isActive; }
    public void setDepartment(String department){ this.department = department; }
    public void setAge(int age)                { this.age = age; }

    // equals & hashCode (needed for Q19 - duplicates by ID)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee)) return false;
        Employee e = (Employee) o;
        return id == e.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // toString
    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                ", isActive=" + isActive +
                ", department='" + department + '\'' +
                ", age=" + age +
                '}';
    }


    // ===== SAMPLE DATA =====

}