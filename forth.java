public class forth {
    public static void main(String[] args) {

        Laptop lp=new Laptop();

        //lp.name="HP";
        //lp.version="core i5";
        //lp.windows="11";
        //lp.ram="8gb";


        //System.out.println("Laptop name:"+lp.name);
        //System.out.println("version:"+lp.version);
        //System.out.println("windows:"+lp.windows);
        //System.out.println("ram:"+lp.ram);

        lp.working();
        lp.studing();
        

    }
    
}

class Laptop{

    String version="i5";



    //String name;
    //String version;
    //String windows;
    //String ram;


    public void working(){
        String name="HP";    //local variable
        System.out.println("i am working");
        System.out.println("Laptop name is:"+name);
        System.out.println("laptop version is:"+version);
    }

    public void studing(){

        System.out.println("i am studing");
        
        System.out.println("version is:"+version);
    }


}
