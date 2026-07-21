public class ccc {

    
    //indentionalp
    public static void main(String[] args) {

        Student stud=new Student();

        stud.studentAge=25;
        stud.studentId=101;
        stud.studentName="chikita";
        stud.studentMobile="9021242034";

        System.out.println(stud.studentAge);
        System.out.println(stud.studentId);
        System.out.println(stud.studentMobile);
        System.out.println(stud.studentName.toUpperCase());


        stud.eating();  // method calling
        stud.running();
    }
}

class Student{
    int studentId;
    String studentName;
    int studentAge;
    String studentMobile;


    //method defination
    public void eating(){
        System.out.println("i am eating");
    }

    public void running(){
        System.out.println("i am running");
    }
}
