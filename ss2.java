public class ss2 {
    public static void main(String[] args) {
        
        String a="A";

        String b="B";

        String c=new String("A");

        System.out.println(a==b);    //check the memory address
        System.out.println(a.equals(c));   //check the value
        System.out.println(b.equals(c));
    }
    
}
