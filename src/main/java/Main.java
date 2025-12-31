public class Main {
    static void main() {
        System.out.println("*****Builder Pattern*****");
        //creating director objects
        StudentRegistrationDirector enggStudentDirector = new StudentRegistrationDirector(new EngineeringBuilder());
        StudentRegistrationDirector mbaStudentDirector = new StudentRegistrationDirector(new MBAStudentBuilder());

        //creating students using different builder
        Student enginneringStudent = enggStudentDirector.createStudent();
        Student mbaStudent = mbaStudentDirector.createStudent();
        System.out.println("STudent Details:  " + enginneringStudent.toString());
        System.out.println("STudent details:  " + mbaStudent.toString());
    }

}
