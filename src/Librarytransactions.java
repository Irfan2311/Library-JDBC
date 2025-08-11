import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Librarytransactions {
    public static void main(String[] args) throws Exception{
        /*Library Database*/
        String url = "jdbc:mysql://localhost:3306/library";
        String username = "root";
        String password = "Ir200329#$";
        Connection con = DriverManager.getConnection(url, username, password);
        Statement st = con.createStatement();

        /*Creating Table Transactions*/
        String sql1="create table transactions (" +
                "transaction_id INT PRIMARY KEY, " +
                "book_id int, " +
                "user_id int, " +
                "transaction_status varchar(30), "+
                "foreign key (book_id) references books(book_id)," +
                "foreign key (user_id) references users(user_id))";
        st.executeUpdate(sql1);
        System.out.println("Table created Successfully");

        /*Inserting values in table*/
        String sql2="insert into transactions(transaction_id,book_id,user_id,transaction_status) values " +
                "(411,1101,302,'Done'),"+
                "(412,1103,301,'Pending'),"+
                "(413,1104,302,'Pending'),"+
                "(414,1102,303,'Done'),"+
                "(415,1103,304,'Done')";
        int rows= st.executeUpdate(sql2);
        System.out.println("Rows inserted successfully"+rows);

        /*Fetch Table Details*/
        String sql3="select * from transactions";
        ResultSet rs= st.executeQuery(sql3);
        while(rs.next()){
            Integer transaction_id=rs.getInt(1);
            Integer book_id=rs.getInt(2);
            Integer user_id=rs.getInt(3);
            String transaction_status=rs.getString(4);
            System.out.println("Transaction id:"+transaction_id+" "+"Book id:"+book_id +" "
                    +"User id:"+user_id+" "+"Transaction Status:"+transaction_status);
        }

        /*Insert operation*/
        String sql4="insert into transactions(transaction_id,book_id,user_id,transaction_status) values"+"(416,1105,302,'Pending')";
        int rowinsertion = st.executeUpdate(sql4);
        System.out.println("Single row inserted successfully"+rowinsertion);

        /*Update operation*/
        String sql5="update transactions set transaction_status='Done' where transaction_id=412";
        int rowupdate= st.executeUpdate(sql5);
        System.out.println("Updated successfully"+rowupdate);

        /*Delete Operation*/
        String sql6="delete from transactions where transaction_id=413";
        int rowdeleted= st.executeUpdate(sql6);
        System.out.println("Deleted Successfully"+rowdeleted);
    }
}
