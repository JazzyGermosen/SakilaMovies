import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SakilaDataManager {

    //Creating the obbjects
    private DataSource dataSource;
    // Data source constructor
    public SakilaDataManager(DataSource dataSource){
        this.dataSource = dataSource;
    }

    public list<Product> getAllProducts() {

        list<Product> products = new ArrayList<>();

        String sql = "SELECT ProductID " +
                " , ProductName " +
                " , UnitPrice " +
                "FROM products;";

        try(
                //get a connection from the pool
                Connection connection = this.dataSource.getConnection();

                //creating a prepared statement using the passed in connection
                PreparedStatement preparedStatement = connection.prepareStatement("""
                        
                        
                        """);
                ){
                    try( ResultSet results = preparedStatement.executeQuery()){
                        Product product = new Product(
                          results.getString("ProductName""),
                          results.getDouble("UnitPrice"),
                          results.getInt()
                        );
                    }

        }catch (SQLException e){
            System.out.println("sorry error, rebooting");
            System.exit(1);
        }


        ResultSet results = statement.executeQuery(sql);

        while (results.next())
        {
            int id = results.getInt("ProductID");
            String name = results.getString("ProductName");
            double price = results.getDouble("UnitPrice");
            Product product = new Product(id, name, price);
            products.add(product);
        }
        return products;
    }
    public List<Product> getProductsInPriceRange(float min, float max) {
        // find products in price range
    }
}
