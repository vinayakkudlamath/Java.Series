class VTU{
int external_marks=45;

}

class college extends VTU{
    int internal_marks=45;
}
class student extends college{
int test_marks=45;
}
public class inhertance{
    public static void main(String[] args){
        student s=new student();
        int total_marks=s.external_marks+s.internal_marks+s.test_marks;
        char grade;
        if(total_marks>=90){
            grade='A';
        }
        else if(total_marks>=80){
            grade='B';
        }
        else if(total_marks>=70){
            grade='C';
        }
        else if(total_marks>=60){
            grade='D';
        }
        else{
            grade='F';
        }

        System.out.println("Total marks: " + total_marks);
        System.out.println("Grade: " + grade);
    }
}


