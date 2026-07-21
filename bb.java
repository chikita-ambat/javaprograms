public class bb {

    public static void main(String[] args) {

        Company com=new Company();

        com.working();
        com.hiring();
        
    }
    
}

class Company{

    String wifi="bbbbb";//instance variable

    public void working(){
        String name="ssss"; //local variable
        System.out.println("people are working....."+name);
        System.out.println("wifi:"+wifi);
    }

    public void hiring(){
        System.out.println("we are hiring");
        System.out.println("wifi is :"+wifi);
    }
}
