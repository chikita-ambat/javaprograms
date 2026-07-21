public class palindrom2 {

    public static void main(String[] args) {
        
        String s="level";

        String t="";

        for(int i=s.length()-1;i>=0;i--){

            t=t+s.charAt(i);
        }

        
        if(s.equals(t)==true){
            System.out.println("string  is palindrom");
        }
        else{
            System.out.println("string is not palindrom");
        }
    }
    
}
