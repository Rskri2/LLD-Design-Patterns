package Pattern.Builder;

public class Main {
    public static void main(String[] args) {
        StudentBuilder student = new StudentBuilder();
        Student student1 = student.addFatherName("fname").addMotherName("mname").addName("ram").build();
        System.out.println(student1.name);
    }
}
