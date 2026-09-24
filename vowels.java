public class vowels {

        public static void main(String[] args) {


                

                String s="Welcome to pune";

                char[] arr=s.toCharArray();
                int counter=0;

                for(int i=0;i<arr.length;i++){

                        if(arr[i]=='a'||arr[i]=='i'||arr[i]=='o'||arr[i]=='e'||arr[i]=='u'){

                                counter++;
                        }
                        


                }
                System.out.println(counter);
                





        }
        
}
