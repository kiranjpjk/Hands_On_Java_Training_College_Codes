//"Write a Java program that defines a class Book with attributes title and price.
//Creates an array of Book objects. Accepts details for 3 books and prints them."

class Book{
    String title;
    int price;

}
public class Arr_Oops_5 {
    public static void main(String[] args) {
        Book o1 = new Book();
        Book o2 = new Book();
        Book o3 = new Book();

        o1.title = "Kiran's Book";
        o2.title = "Venky's Book";
        o3.title = "Sai's Book";

        o1.price = 545;
        o2.price = 846;
        o3.price = 733;

        Book[] obj = new Book[3];
        obj[0] = o1;
        obj[1] = o2;
        obj[2] = o3;

        for(int i = 0; i < obj.length; i++){
            System.out.println(obj[i].title + " - Price is : " + obj[i].price);
        }

    }
}
