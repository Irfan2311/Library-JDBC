import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Librarybooks {
    public static void main(String[] args) throws Exception{
        /*Library Database*/
        String url = "jdbc:mysql://localhost:3306/library";
        String username = "root";
        String password = "Ir200329#$";
        Connection con = DriverManager.getConnection(url, username, password);
        Statement st = con.createStatement();

        /*Creating Table Books*/
        String sql1="create table books (" +
                "book_id INT PRIMARY KEY, " +
                "book_name VARCHAR(50), " +
                "book_author VARCHAR(10))";
        st.executeUpdate(sql1);
        System.out.println("Table created Successfully");

        /*Inserting values in table*/
        String sql2="insert into books(book_id,book_name,book_author) values " +
                "(1101,'DaVinciCode','Dan Brown'),"+
                "(1102,'Alchemist','Paulo'),"+
                "(1103,'KiteRunner','Hosseini'),"+
                "(1104,'BookThief','Markus'),"+
                "(1105,'Hobbit','Tolkien')";
        int rows= st.executeUpdate(sql2);
        System.out.println("Rows inserted successfully"+rows);

        /*Fetch Table Details*/
        String sql3="select * from books";
        ResultSet rs= st.executeQuery(sql3);
        while(rs.next()){
            Integer book_id=rs.getInt(1);
            String book_name=rs.getString(2);
            String book_author=rs.getString(3);
            System.out.println("Book id:"+book_id+" "+"Book name:"+book_name +" "+"Book author:"+book_author);
        }

        /*Insert operation*/
        String sql4="insert into books(book_id,book_name,book_author) values"+"(1106,'Animal Farm','Orwell')";
        int rowinsertion = st.executeUpdate(sql4);
        System.out.println("Single row inserted successfully"+rowinsertion);

        /*Update operation*/
        String sql5="update books set book_name='Azarath Zinthos' where book_id=1103";
        int rowupdate= st.executeUpdate(sql5);
        System.out.println("Updated successfully"+rowupdate);

        /*Delete Operation*/
        String sql6="delete from books where book_id=1106";
        int rowdeleted= st.executeUpdate(sql6);
        System.out.println("Deleted Successfully"+rowdeleted);
    }
}
