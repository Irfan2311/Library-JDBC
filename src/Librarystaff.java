import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Librarystaff {
    public static void main(String[] args) throws Exception{
        /*Library Database*/
        String url = "jdbc:mysql://localhost:3306/library";
        String username = "root";
        String password = "Ir200329#$";
        Connection con = DriverManager.getConnection(url, username, password);
        Statement st = con.createStatement();

        /*Creating Table Users*/
        String sql1="create table staff (" +
                "staff_id int primary key, " +
                "staff_name varchar(30)," +
                "staff_email varchar(100))";
        st.executeUpdate(sql1);
        System.out.println("Staff Table created Successfully");

        /*Inserting values in table*/
        String sql2="insert into staff(staff_id,staff_name,staff_email) values " +
                "(396,'Arjun','ArjunV@email.com'),"+
                "(397,'Sujay','VermaSujay@email.com'),"+
                "(398,'Ranjan','RanjanKP@email.com'),"+
                "(399,'Sowmya','KSowmya@email.com')";
        int rows= st.executeUpdate(sql2);
        System.out.println("Staff Rows inserted successfully"+rows);

        /*Fetch Table Details*/
        String sql3="select * from staff";
        ResultSet rs= st.executeQuery(sql3);
        while(rs.next()){
            Integer staff_id=rs.getInt(1);
            String staff_name=rs.getString(2);
            String staff_email=rs.getString(3);
            System.out.println("Staff id:"+staff_id+" "+"Staff name:"+staff_name +" "+"Staff email:"+staff_email);
        }

        /*Insert operation*/
        String sql4="insert into staff(staff_id,staff_name,staff_email) values"+"(400,'Verma','VermaRanjan@email.com')";
        int rowinsertion = st.executeUpdate(sql4);
        System.out.println("Staff Single row inserted successfully"+rowinsertion);

        /*Update operation*/
        String sql5="update staff set staff_email='VarunVerma@email.com' where staff_id=400";
        int rowupdate= st.executeUpdate(sql5);
        System.out.println(" staff Updated successfully"+rowupdate);

        /*Delete Operation*/
        String sql6="delete from staff where staff_id=398";
        int rowdeleted= st.executeUpdate(sql6);
        System.out.println("staff Deleted Successfully"+rowdeleted);
    }
}
