public class Employee {
    private String id;
    private String name;
    private int salary;

    public Employee() {
    }

    public Employee(String id, String name, int salary) {
        if (id != null && !id.trim().isEmpty()) {
            this.id = id;
        }
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
        setSalary(salary);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id != null && !id.trim().isEmpty()) {
            this.id = id;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("the salary should by negative");
        }
    }

    public int AnnualSalary() {
        this.salary *= 12;
        return this.salary;
    }

    public int raisedSalary(int percent) {
        if (percent > 0) {
            int raiseAmount = (this.salary * percent) / 100;
            this.salary += raiseAmount;
        } else {
            System.out.println("the percent should by negative");
        }
        return this.salary;
    }

    @Override
    public String toString() {
        return "Employee[id=" + id + ", name=" + name + ", salary=" + salary + "]";
    }

}