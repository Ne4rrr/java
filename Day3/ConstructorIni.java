public class ConstructorIni {
    public static void main(String[] args) {
        Book b1= new Book("Shyamchi Aai","Sane Guruji","100 Rs");
        
        System.out.println("THe details of book are" );
        System.out.println(b1.BookDetails("Rich dad poor dad", "Someone rich", "Rs199"));

        
    }
    
}

class Book{
    String bookTitle; String bookAuthor; String bookPrice;
    
    Book(String bookTitle, String bookAuthor, String bookPrice){
        System.out.println("inside parameterized constructor");
        
    }

   String  BookDetails(String bookTitle1, String bookAuthor1,String bookPrice1){
        return (String) " title: "+bookTitle + " author:" +bookAuthor  +"price: "+bookPrice;


    }
    

}
