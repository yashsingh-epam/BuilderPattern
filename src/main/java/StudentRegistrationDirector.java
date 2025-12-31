public class StudentRegistrationDirector {
    StudentBuilder studentBuilder;
    StudentRegistrationDirector(StudentBuilder studentBuilder){
        this.studentBuilder=studentBuilder;
    }

    public Student createStudent(){
        if (studentBuilder instanceof EngineeringBuilder) {
             return createEngineeringStudent();
             } else if (studentBuilder instanceof MBAStudentBuilder) {
             return createMBAStudent();
             }
         return null;
    }

    private Student createEngineeringStudent(){
        return studentBuilder.setRollNumber(1).setAge(22).setName("Yash").setSubjects().build();
    }

    private Student createMBAStudent(){
        return studentBuilder.setRollNumber(2).setAge(25).setEmailId("monica@google.com").setName("Monica").setSubjects().build();
    }



}
