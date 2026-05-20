package studentsmanagementsystem;

public class Students {
    private int id;
    private String name;
    private String dept;
    private int age;
    private String email;

    public Students(int id, String name, String dept, int age, String email) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.age = age;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDept() {
        return dept;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }
}