public class palindroms {
    public static void main(String[] args) {
        
        String  s="ana";

        String t="";

        for(int i=s.length()-1;i>=0;i--)
        {
            t=t+s.charAt(i);  //reverse string
        }
        
            System.out.println(s);
            System.out.println(t);
        if(s.equals(t)==true)
        {
            System.out.println("String is palindrome");
        }
        else{
            System.out.println("String is not palindrome");
        }

        
    }
    
}
