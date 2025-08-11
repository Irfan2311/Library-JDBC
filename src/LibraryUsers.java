import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class LibraryUsers {
    public static void main(String[] args) throws Exception {
        /*Library Database*/
        String url = "jdbc:mysql://localhost:3306/library";
        String username = "root";
        String password = "Ir200329#$";
        Connection con = DriverManager.getConnection(url, username, password);
        Statement st = con.createStatement();

        /*Check available databases*/
        String sql1 = "show databases";
        ResultSet rs1 = st.executeQuery(sql1);
        System.out.println("Available Databases:");
        while (rs1.next())
        {
            System.out.println(rs1.getString(1));
        }

        /*Creating Library database*/
        String sql2="create database library";
        st.executeUpdate(sql2);
        System.out.println("Database created successfully");

        /*Creating Table Users*/
        String sql3="CREATE TABLE users (" +
                "user_id INT PRIMARY KEY, " +
                "user_name VARCHAR(50), " +
                "user_gender VARCHAR(10))";
        st.executeUpdate(sql3);
        System.out.println("Table created Successfully");

        /*Inserting values in table*/
        String sql4="insert into users(user_id,user_name,user_gender) values " +
                "(301,'Ali','Male'),"+
                "(302,'Ubada','Male'),"+
                "(303,'Saad','Male'),"+
                "(304,'Aisha','Female'),"+
                "(305,'Fatima','Female')";
        int rows= st.executeUpdate(sql4);
        System.out.println("Rows inserted successfully"+rows);

        /*Fetch Table Details*/
        String sql5="select * from users";
        ResultSet rs= st.executeQuery(sql5);
        while(rs.next()){
            Integer user_id=rs.getInt(1);
            String user_name=rs.getString(2);
            String user_gender=rs.getString(3);
            System.out.println(user_id+" "+user_name +" "+user_gender);
        }

        /*Insert operation*/
        String sql6="insert into users(user_id,user_name,user_gender) values"+"(306,'Azra','Female')";
        int rowinsertion = st.executeUpdate(sql6);
        System.out.println("Single row inserted successfully"+rowinsertion);

        /*Update operation*/
        String sql7="update users set user_name='Azam' where user_id=303";
        int rowupdate= st.executeUpdate(sql7);
        System.out.println("Updated successfully"+rowupdate);

        /*Delete Operation*/
        String sql8="delete from users where user_id=306";
        int rowdeleted= st.executeUpdate(sql8);
        System.out.println("Deleted Successfully"+rowdeleted);
    }
}
