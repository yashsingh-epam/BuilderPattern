import java.util.List;

public class Student {
    //mandatory fields
    int rollNumber;
    int age;
    String name;

    //Optional Fields
    String fatherName;
    String motherName;
    String emailId;
    List<String> subjects;

    Student(StudentBuilder builder) {
        this.rollNumber = builder.rollNumber;
        this.age = builder.age;
        this.name = builder.name;
        this.fatherName = builder.fatherName;
        this.motherName = builder.motherName;
        this.emailId = builder.emailId;
        this.subjects = builder.subjects;
    }


    @Override
    public String toString() {
        return "Student{" +
                "age=" + age +
                ", rollNumber=" + rollNumber +
                ", name='" + name + '\'' +
                ", fatherName='" + fatherName + '\'' +
                ", motherName='" + motherName + '\'' +
                ", emailId='" + emailId + '\'' +
                ", subjects=" + subjects +
                '}';
    }
}
