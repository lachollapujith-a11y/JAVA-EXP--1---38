class Book{
    String bname;
    String bauthor;
    int price;
    Book(){
        bname="unknown";
        bauthor="unknown";
        price=0;
    }
    Book(String n,String a){
        bname=n;
        bauthor=a;
    }
    Book(String n1,String a1,int p){
        bname=n1;
        bauthor=a1;
        price=p;
    }
    void display(){
        System.out.println("book name="+bname);
        System.out.println("book author="+bauthor);
        System.out.println("book price="+price);
        System.out.println("---------------------------");
    }
}
class driver{
    public static void main(String[] args) {
        Book b1=new Book();
        Book b2=new Book("python","guido van rossum");
        Book b3=new Book("java","james gosling",500);
        b1.display();
        b2.display();
        b3.display();
    }
}