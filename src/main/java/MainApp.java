import org.apache.commons.dbcp2.BasicDataSource;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class MainApp {

    // Creating the scanner outside of the main method so that it could be called anywhere
    Scanner myScanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Creating an if statement that will take will look for the username and password based
        if (args.length != 2) {
            System.out.println("This application needs two arguments to run: A username and password to access the database");
            System.exit(1);
        }

        //Get the username and password from args[]
        String username = args[0];
        String password = args[1];

        //Instead of creating a connection we are going to use a data manager
        // we are going to store the url in a variable

        String url = "jdbc:mysql://localhost:3306/northwind";

        try (
                    BasicDataSource dataSource = new BasicDataSource()
                ) {

        } catch (
                SQLException e) {
            System.out.

                    println("Could not connect to the database");
            System.

                    exit(1);
        }

    }
}

    }

public static void menuList() {
    boolean isRunning = true;

    while (isRunning) {
        System.out.println("""
                
                What do you want to do?
                
                1)Display actor by FirstName
                2)Display actor by Last Name
                3)Display actor by film acted in
                0)Exit the app
                
                
                """);

        switch (myScanner.nextInt()) {
            case 1:
                displayAllProducts(connection);
                break;
            case 2:
                displayAllCustomers(connection);
                break;
            case 3:
                displayAllEmployees(connection);
                break;
            case 4:
                displayAllSuppliers(connection);
                break;
            case 5:
                displayAllCategories(connection);
            case 0:
                System.out.println("Exiting program now");
                isRunning = false;
            default:
                System.out.println("Invalid Choice");

        }


    }
