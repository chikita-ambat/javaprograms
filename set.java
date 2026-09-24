public class set {
        public static void main(String[] args) {

                flipcart order=new flipcart("chikita","9021242034",8990.90);

                System.out.println(order.name);
                
        }
        
}

class flipcart{

        String name;
        String mobile;
        double price;

        public flipcart(String s,String a,double i){

                this.name=s;
                this.mobile=a;
                this.price=i;
        }
}
