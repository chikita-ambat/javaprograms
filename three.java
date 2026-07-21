public class three {

    public static void main(String[] args) {

        Animal an=new Animal();

        an.colour="yellow";
        an.name="tiger";
        an.eyes=2;
        an.legs=4;

        System.out.println(an.colour);
        System.out.println(an.name);
        System.out.println(an.eyes);
        System.out.println(an.legs);

        


        System.out.println("*****************");


        Animal a2=new Animal();

        a2.colour="red";
        a2.name="dear";
        a2.eyes=2;
        a2.legs=4;

        System.out.println(a2.colour);
        System.out.println(a2.eyes);
        System.out.println(a2.legs);
        System.out.println(a2.name);

        an.running();
        an.eat();
        

        
        
    }
    
}

class Animal{

    String colour;
    String name;
    int eyes;
    int legs;

    public void running(){

        System.out.println("tiger is run fast ");
    }

    public void eat(){
        System.out.println("tiger eat ");
    }
}
