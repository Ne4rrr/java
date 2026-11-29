public class LibraryMgmt {
    public static void main(String[] args) {
        Book2 b = new Book2(101, "Shyamvhi aai", "SAne Guruji");
        Book2 b1 = new Book2(102, "Hello world", "programmer101");
        b.displayed();
        b.issueBook();
        b1.displayed();
        b1.returnBook();
        b.issueBook();
        b.returnBook();
    }
    
}

class Book2{
    private int id; private String author,title; private boolean availability=true;
    Book2(int id, String title, String author){
        this.id=id; this.title=title; this.author=author; 

    }
    
    void issueBook(){
        if(availability){
            availability=false;
            System.out.println(title+" has bee issued");
        }else{
            System.out.println(title+" is not available");
        }
    }

    void returnBook(){
        if(availability==false){
            availability=true;
            System.out.println(title+" has been retuened ");
        }else{
            System.out.println(title+" Cant be returned");
        }
    }
    void displayed(){
        System.out.println(title+ " "+id+ " by "+author+" Availability:"+availability);
    }
}
