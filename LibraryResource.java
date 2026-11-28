import java.util.*;

class LibraryResourceN{
    protected String isbn;
    protected String bookTitle;
    
    public LibraryResourceN(String isbn ,String bookTitle){
        this.isbn = isbn;
        this.bookTitle = bookTitle;
    }
    public String getISBN(){
        return isbn;
    }
    public String getbookTitle(){
        return bookTitle;
    }
    public void displayBook(){
        System.out.println("[<" + isbn + ">]" + "<" + bookTitle);
    }
}
class TextBook extends LibraryResourceN{
    private int edition;
    
    public TextBook(String isbn , String bookTitle , int edition){
        super(isbn,bookTitle);
        this.edition = edition;
    }
    public int getediton(){
        return edition;
    }
    @Override
    public void displayBook(){
        //System.out.println("[<" + getISBN() + ">]" + "<" + getbookTitle() + ">" + edition);
        System.out.println("[" + isbn + "] " + bookTitle + " - Edition " + edition);
    }
}
public class LibraryResource{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n = sc.nextInt();
        sc.nextLine();
        LinkedList<TextBook> book = new LinkedList<>();
        for(int i = 0; i < n; i++){
            String N = sc.next();
            String title = sc.next();
            int ed = sc.nextInt();
            book.addLast(new TextBook(N, title , ed));
        }
        String N1 = sc.next();
        String titleN = sc.next();
        int edN = sc.nextInt();
        book.addFirst(new TextBook(N1, titleN , edN));

        TextBook first = book.pollFirst();
        System.out.print("Reshelved: ");
        if (first != null) {
            first.displayBook();
        }
        
        for(TextBook t1 : book){
            t1.displayBook();
        }
        sc.close();

    }
}