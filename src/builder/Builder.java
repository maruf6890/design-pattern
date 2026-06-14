package builder;
// Builder class
public  class Builder {

    private String name;
    private int age;
    private String department;
    private double cgpa;
    private String address;


    public Builder setName(String name) {
        this.name = name;
        return this;
    }

    public Builder setAge(int age) {
        this.age = age;
        return this;
    }

    public Builder setDepartment(String department) {
        this.department = department;
        return this;
    }

    public Builder setCgpa(double cgpa) {
        this.cgpa = cgpa;
        return this;
    }

    public Builder setAddress(String address) {
        this.address = address;
        return this;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getAddress() {
        return address;
    }

    public double getCgpa() {
        return cgpa;
    }

    public Student build() {
        return new Student(this);
    }



}