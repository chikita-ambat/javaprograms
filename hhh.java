public class hhh {
    public static void main(String[] args) {

        Hotel h1=new Hotel();

        h1.hotelAddress="nalstop";
        h1.hotelName="hotel samudra";
        h1.hotelspmenu="onlyveg";
        h1.hotelno="7347289889";

        System.out.println(h1.hotelAddress);
        System.out.println(h1.hotelName);
        System.out.println(h1.hotelno);
        System.out.println(h1.hotelspmenu);



         Hotel h2=new Hotel();

        h2.hotelAddress="pune";
        h2.hotelName="vikas";
        h2.hotelspmenu="onlyveg";
        h2.hotelno="7347289889";

        System.out.println(h2.hotelAddress);
        System.out.println(h2.hotelName);
        System.out.println(h2.hotelno);
        System.out.println(h2.hotelspmenu);
        
    }
    
}

class Hotel{

    //variables

    String hotelName;
    String hotelAddress;
    String hotelspmenu;
    String hotelno;
}
