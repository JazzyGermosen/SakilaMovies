import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Actor {

    // creating the objects for the actor class
    private int actorId;
    private String firstName;
    private String lastName;

    public Actor(int actorId, String firstName, String lastName) {
        this.actorId = actorId;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public static void searchByFirstName(BasicDataSource basicDataSource){
        //should return a list of actors
        try(
                //getting a connection from the pool
                Connection connection = basicDataSource.getConnection();
                // creating prepared statement
                PreparedStatement preparedStatement = connection.prepareStatement("""
                        Select
                            FirstName,
                            Lastname
                        From
                            Actor
                        Where
                            
                        
                        """)
                ){
                    try(ResultSet results = preparedStatement.executeQuery()){
                        //printResult(set)
                    }catch (SQLException e){
                        System.out.println("Sorry Error detected");
                    }

        }catch (SQLException e){
            System.out.println("Could not get actor name");
            System.exit(1);
        }

    }

    public static void searchByLastName(BasicDataSource basicDataSource){
        //should return a list of actors
        try(
                //getting a connection from the pool
                Connection connection = basicDataSource.getConnection();
                // creating prepared statement
                PreparedStatement preparedStatement = connection.prepareStatement("""
                        Select
                            FirstName,
                            Lastname
                        From
                            Actor
                        Where
                            
                        
                        """)
        ){
            try(ResultSet results = preparedStatement.executeQuery()){
                //printResult(set)
            }catch (SQLException e){
                System.out.println("Sorry Error detected");
            }

        }catch (SQLException e){
            System.out.println("Could not get actor name");
            System.exit(1);
        }

    }



    @Override
    public String toString() {
        return "Actor{" +
                "actor='" + actorId + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                '}';

    }

    public int getActorId() {
        return actorId;
    }

    public void setActorId(int actorId) {
        this.actorId = actorId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}
