class practice{

        public static void main(String[]args){

                // Aeroplane aro=new Aeroplane(1);

               // Aeroplane aro1=new Aeroplane(4,6);//c

                //Aeroplane aro2=new Aeroplane();

                Aeroplane aro3=new Aeroplane(2,1,1);


                
        }
}

class Aeroplane{

        public Aeroplane(){
               // this(5,3,2);    D
               //this(4);  //b

                System.out.println("A");

        }

        public Aeroplane(int i){   //this constructor call

               // this(8,9);
               //this(5,3);  //c

               this();
                System.out.println("B");
        }

        public Aeroplane(int i,int j){
                //this(8,9,6);
                //this();    A

               // this(4,2,1);

               this(2);

                System.out.println("C");
        }

        public Aeroplane(int i,int j,int k){
                //this();
                // this(3);     B 

                this(2,1);

                System.out.println("D");
        }
}