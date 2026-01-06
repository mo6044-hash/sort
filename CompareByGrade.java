import java.util.Comparator;
public class CompareByGrade implements Comparator<Student> {

    public int compare(Student c, Student d){

        return c.getGrade() - d.getGrade();
    }

}

//getGrade()