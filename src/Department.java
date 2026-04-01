

import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

public class Department {




    private int deptId;
    private String deptName;
    private String location;
    private List<Employee> employees;

    // No-arg Constructor
    public Department() {}

    // All-arg Constructor
    public Department(int deptId, String deptName, String location, List<Employee> employees) {
        this.deptId = deptId;
        this.deptName = deptName;
        this.location = location;
        this.employees = employees;
    }

    // Getters
    public int getDeptId()             { return deptId; }
    public String getDeptName()        { return deptName; }
    public String getLocation()        { return location; }
    public List<Employee> getEmployees(){ return employees; }

    // Setters
    public void setDeptId(int deptId)              { this.deptId = deptId; }
    public void setDeptName(String deptName)       { this.deptName = deptName; }
    public void setLocation(String location)       { this.location = location; }
    public void setEmployees(List<Employee> employees){ this.employees = employees; }

    // equals & hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Department)) return false;
        Department d = (Department) o;
        return deptId == d.deptId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(deptId);
    }

    // toString
    @Override
    public String toString() {
        return "Department{" +
                "deptId=" + deptId +
                ", deptName='" + deptName + '\'' +
                ", location='" + location + '\'' +
                ", employees=" + employees +
                '}';
    }


    // ===== SAMPLE DATA =====

}