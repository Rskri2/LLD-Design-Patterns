package Pattern.Builder;

import java.util.List;

public class StudentBuilder {

    public Student student;
    public StudentBuilder(){
        this.student = new Student();
    }

    public StudentBuilder addFatherName(String fatherName){
        this.student.fatherName = fatherName;
        return this;
    }
    public StudentBuilder addName(String name){
        this.student.name = name;
        return this;
    }
    public StudentBuilder addMotherName(String motherName) {
        this.student.motherName = motherName;
        return this;
    }
    public StudentBuilder addRollNumber(int rollNumber){
        this.student.rollNumber = rollNumber;
        return this;
    }
    public StudentBuilder addSubjects(List<String>subjects){
        this.student.subjects.addAll(subjects);
        return this;
    }
    public Student build(){
        return this.student;
    }
}
