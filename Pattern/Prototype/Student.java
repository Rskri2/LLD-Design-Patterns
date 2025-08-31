package Pattern.Prototype;

public class Student implements Prototype {
    private int id;
    private int rollNumber;
    private String  name;
    public Student(int id, int rollNumber, String name){
        this.id = id; this.rollNumber = rollNumber; this.name = name;
    }
    @Override
    public Prototype cloneObj() {
        return new Student(id, rollNumber, name);
    }
}
