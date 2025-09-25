public class Main {

    public static void main(String[] args) {


        Catalog<Book> books = new Catalog<>();
        books.add(new Book("Life in Ai","Mia"));
        books.add(new Book("How cocked AI","Vadim"));

        books.print();

        try{
            books.find(new Book("C++","Maer"));
        }
        catch(ItemNotFindException e){
            System.out.println(e);
        }
    }
}
