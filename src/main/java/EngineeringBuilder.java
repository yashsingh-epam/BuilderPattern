import java.util.ArrayList;
import java.util.List;

public class EngineeringBuilder extends StudentBuilder{
    @Override
    public StudentBuilder setSubjects(){
        List<String> enggSubjectList=new ArrayList<>();
        enggSubjectList.add("OS");
        enggSubjectList.add("Dsa");
        enggSubjectList.add("COA");
        enggSubjectList.add("DBMS");
        this.subjects=enggSubjectList;
        return this;
    }
}
