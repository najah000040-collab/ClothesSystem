
import com.clothingstore.database.ProductDAO;
import model.Product;



public class ClothingStoreManagementSystem {

    public static void main(String[] args) {

          ProductDAO dao = new ProductDAO();

    // Delete Product
    dao.deleteProduct(1);

    // Display Products
    for (Product p : dao.getAllProducts()) {

        System.out.println("ID: " + p.getId());
        System.out.println("Name: " + p.getName());
        System.out.println("Price: " + p.getPrice());
        System.out.println("Quantity: " + p.getQuantity());
    }
    }   
}
