package labprograms.bookdriver01;
class Book{
    int bookId;
    String bookName;
    String author;
    double price;
    //1.default constructor
    Book(){
        bookId=101;
        bookName="unknown";
        author="unkonwn";
        price=0.0;
    }
    Book(int bookId,String bookName,String author,double price){
        this.bookId=bookId;
        this.bookName=bookName;
        this.author=author;
        this.price=price;
    }
    //3.0verloaded constructor(2 parameters)
    Book(int bookId,String bookName){
        this.bookId=bookId;
        this.bookName=bookName;
        this.author="not Assigned";
        this.price=0.0;
    }
    //4.overloaded constructor(3 parameters)
    Book(int bookId,String bookName,String author){
        this.bookId=bookId;
        this.bookName=bookName;
        this.author=author;
        this.price=price;
    }
    //display method
    void display(){
        System.out.println("Book ID:"+ bookId);
        System.out.println("Book Name:"+ bookName);
        System.out.println("author:"+ author);
        System.out.println("price:"+price);
        System.out.println("-----------------------------------------------------------------");
    }

    }




public class BookDriver {
    public static void main(String[] args) {
        //1.calling defalut
        Book b1=new Book();
        //2.calling parameterized
        Book b2=new Book(102,"java programming","saketh",560.00);
        //3.calling overloaded
        Book b3=new Book(103,"python programming");
        //4.calling (3 para)
        Book b4=new Book(104,"EFFECTIVE java","kishor");
        //Display all objects
        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }

}
