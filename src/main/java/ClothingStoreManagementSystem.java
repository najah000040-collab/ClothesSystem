
import com.clothingstore.database.DatabaseManager;
import java.sql.Connection;
import java.sql.SQLException;

public class ClothingStoreManagementSystem {

    public static void main(String[] args) {

        try {
            Connection con = DatabaseManager.getConnection();

            System.out.println("Database Connected Successfully!");

            con.close();

        } catch (SQLException e) {
            System.out.println("Connection Failed!");
            System.out.println(e.getMessage());
        }
    }
}
