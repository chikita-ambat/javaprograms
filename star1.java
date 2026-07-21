class star1{

    public static void main(String[] args) {
        
        int i,j; //   * 
                    //**
                    //***
                    //****

        for(i=1;i<=4;i++)         //i=1 1<=4 true j=1 1<=1 true print * same again i=2 2<=4 true j=1 1<=2 true print * 2<=2 true print * same all condions
        {
            for(j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
}