package builder;
public class Student {

    private String name;
    private int age;
    private String department;
    private double cgpa;
    private String address;

    public Student(Builder builder) {
        this.name = builder.getName();
        this.age = builder.getAge();
        this.department = builder.getDepartment();
        this.cgpa = builder.getCgpa();
        this.address = builder.getAddress();
    }

    @Override
    public String toString() {
        return name + " " + age + " " +
                department + " " + cgpa + " " +
                address;
    }

    public Student clone(){
        return this;
    }
}