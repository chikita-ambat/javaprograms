public class nine {

    public static void main(String[] args) {

        Book b1=new Book();

        b1.bookName="harry poter series";
        b1.bookauthor="j.k.rowling";
        b1.bookprice=200;


        System.out.println(b1.bookName);
        System.out.println(b1.bookauthor);
        System.out.println(b1.bookprice);

        b1.reading();
        b1.highlighting();


        System.out.println("********");


        Book b2=new Book();
        
        b2.bookName="atomic habits";
        b2.bookauthor="james clear";
        b2.bookprice=500;

        System.out.println(b2.bookName);
        System.out.println(b2.bookauthor);
        System.out.println(b2.bookprice);

        
       
        

    }
    
}

class Book{

    String bookName;
    
    String bookauthor;
    int bookprice;


    public void reading(){
        System.out.println("i am reading book");
    }

    public void highlighting(){
        System.out.println("highlighting the pages......");
    }
}
