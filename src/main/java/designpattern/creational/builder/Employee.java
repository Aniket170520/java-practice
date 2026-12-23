package designpattern.creational.builder;

//Step 1: Create the main class with private final fields
public class Employee {
    private final int id;
    private final String name;
    private final String department;
    private final double salary;
    private final String city;

    //    Step 3: Create a private constructor in the main class
    private Employee(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.department = builder.department;
        this.salary = builder.salary;
        this.city = builder.city;
    }

    //5. Add a static builder() method
    public static Builder builder() {
        return new Builder();
    }

    //Step 2: Create a static inner Builder class
    public static class Builder {
        private int id;
        private String name;
        private String department;
        private double salary;
        private String city;

        //Step 4: Create methods inside the Builder class
        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder department(String department) {
            this.department = department;
            return this;
        }

        public Builder salary(double salary) {
            this.salary = salary;
            return this;
        }

        public Builder city(String city) {
            this.city = city;
            return this;
        }

        //Step 6 Create the build() method inside builder class
        public Employee build() {
            return new Employee(this);
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public String getCity() {
        return city;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                ", city='" + city + '\'' +
                '}';
    }

//    Employee employee = Employee.builder()
//            .id(1)
//            .name("aniket")
//            .city("xyz")
//            .department("IT")
//            .salary(10000)
//            .build();
//
//        System.out.println(employee);
}