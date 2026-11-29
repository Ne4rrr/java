import java.util.ArrayList;

public class OnlineShpCart {
    public static void main(String[] args) {
        ShoppingCart cart= new ShoppingCart();
        cart.addProduct(new Product1(1, "bread", 45));
        cart.addProduct(new Product1(2, "milk", 32));
        cart.addProduct(new Product1(3, "egg", 8));
        cart.displayProducts();
        System.out.println("Total cost of products:"+cart.calcTotalprod()+"INR");
       
    }
  }
    

class Product1{
    int id; String name; double price;
    Product1(int id, String n, double p){
        this.id=id; this.name=n; this.price=p;
    } 

}

class ShoppingCart {
    ArrayList<Product1> products = new ArrayList<>();
    void addProduct(Product1 p){
        products.add(p);
        
    }
    void displayProducts(){
        for (Product1 p : products) {
            System.out.println(p.id+" "+p.name+" "+p.price);
        }
    }

    double calcTotalprod(){
        double total  =0;
        for (Product1 p:products)
            total +=p.price;
            return total;  
        
        
    }

}
