class cs5{
    public static void main(String[] args) {
        
        int[] arr={3,5,8,11};

        for(int i=3;i<11;i++){

            boolean flag=false;

            for(int j=0;j<arr.length;j++){

                if(arr[j]==i){

                    flag=true;
                    break;
                }
            }
            if(flag==true){

            }else{
                System.out.println(i);
            }
        }
    }
}