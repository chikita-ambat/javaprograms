public class seventh {
    public static void main(String[] args) {
        
        Car cr=new Car();
        cr.Name="BMW";
        cr.Model=2026;
        cr.Price="500000000";
        cr.colour="Black";

        System.out.println(cr.Model);
        System.out.println(cr.Name);
        System.out.println(cr.Price);
        System.out.println(cr.colour);

        cr.running();


        System.out.println("***************");


         Car cr1=new Car();
        cr1.Name="fortuner";
        cr1.Model=2025;
        cr1.Price="200000000";
        cr1.colour="white";

        System.out.println(cr1.Model);
        System.out.println(cr1.Name);
        System.out.println(cr1.Price);
        System.out.println(cr1.colour);


        
    }
}

class Car{
    String Name;
    int Model;
    String colour;
    String Price;


    public void running(){
        System.out.println("car is running");

    }
}
