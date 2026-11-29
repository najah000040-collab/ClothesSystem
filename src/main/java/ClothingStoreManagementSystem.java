
import com.clothingstore.database.CustomerDAO;
import com.clothingstore.database.ProductDAO;
import com.clothingstore.database.SaleDAO;
import java.util.ArrayList;
import java.util.List;
import com.clothingstore.model.Customer;
import com.clothingstore.model.Product;
import com.clothingstore.model.Sale;
import com.clothingstore.model.SaleItem;



public class ClothingStoreManagementSystem {

    public static void main(String[] args) {
        
        
      CustomerDAO customerDAO = new CustomerDAO();
        ProductDAO productDAO = new ProductDAO();
        SaleDAO saleDAO = new SaleDAO();

        // Get Customers
        List<Customer> customers = customerDAO.getAllCustomers();

        // Get Products
        List<Product> products = productDAO.getAllProducts();

        if (customers.isEmpty() || products.isEmpty()) {
            System.out.println("No customers or products found!");
            return;
        }

        // Select Customer and Product
        Customer customer = customers.get(0);
        Product product = products.get(0);

        // Create Sale Item
        SaleItem item = new SaleItem(product, 2);

        List<SaleItem> items = new ArrayList<>();
        items.add(item);

        // Calculate Total
        double total = item.getSubtotal();

        // Create Sale
        Sale sale = new Sale(0, total, java.time.LocalDate.now());

        // Add Sale
        saleDAO.addSale(sale, items);

          
          
          
    }   
}
