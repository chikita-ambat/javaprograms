public class ten {

    public static void main(String[] args) {

        Employee e1=new Employee();

        e1.empAddress="Solapur";
        e1.empId=101;
        e1.empName="Chikita";
        e1.empnumber="9021242034";

        System.out.println(e1.empAddress);
        System.out.println(e1.empId);
        System.out.println(e1.empName);
        System.out.println(e1.empnumber);

        e1.working();
        e1.walking();


        System.out.println("***********");

        Employee e2=new Employee();

        e2.empAddress="Pune";
        e2.empId=102;
        e2.empName="uzma";
        e2.empnumber="9021242035";

        System.out.println(e2.empAddress);
        System.out.println(e2.empId);
        System.out.println(e2.empName);
        System.out.println(e2.empnumber);


        
    }
    
}

class Employee{

    int empId;
    String empName;
    String empAddress;
    String empnumber;


    public void working(){
        System.out.println("i am working");
    }

    public void walking(){
        System.out.println("i am walkking");
    }
}
