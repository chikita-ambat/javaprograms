public class sixth {

    public static void main(String[] args) {

        College co=new College();

        co.collegeAddress="pune";
        co.collegeBranches="cse";
        co.collegeName="MIT";
        co.collegefacalty=5;


        System.out.println(co.collegeAddress);
        System.out.println(co.collegeBranches);
        System.out.println(co.collegeName);
        System.out.println(co.collegefacalty);

        System.out.println("*******");


        College co1 =new College();

        co1.collegeAddress="Solapur";
        co1.collegeBranches="Mech";
        co1.collegeName="WIT";
        co1.collegefacalty=6;

        System.out.println(co1.collegeAddress);
        System.out.println(co1.collegeBranches);
        System.out.println(co1.collegeName);
        System.out.println(co1.collegefacalty);


        
    }
    
}


class College{

    String collegeName;
    int collegefacalty;
    String collegeAddress;
    String collegeBranches;

    

}
