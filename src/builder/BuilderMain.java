package builder;

public class BuilderMain {
    public static void main(String[] args) {
        Student s= new Builder().setName("John")
                .setAge(20)
                .setDepartment("Computer Science")
                .setCgpa(3.5)
                .build();
        System.out.println(s.toString());
        Student s2= s.clone();
        System.out.println(s2.toString());
    }

}
