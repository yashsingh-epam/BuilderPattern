import java.util.ArrayList;
import java.util.List;

//This class is for MBA Specific methods
public class MBAStudentBuilder extends StudentBuilder {
    @Override
    public StudentBuilder setSubjects() {
        List<String> mbaSubjectList = new ArrayList<>();
        mbaSubjectList.add("Aooooo");
        mbaSubjectList.add("Biiiiiii");
        mbaSubjectList.add("Ceeeeee");
        mbaSubjectList.add("Deeeeeee");
        this.subjects = mbaSubjectList;
        return this;
    }
}



