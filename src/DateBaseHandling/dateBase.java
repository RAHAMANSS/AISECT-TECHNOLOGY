package DateBaseHandling;
import java.sql.*;//import the sql package

public class dateBase {

    public static void main(String[] args )throws Exception{

        String url="jdbc:mysql://localhost:3306/students_details";
        String user="root";
        String password="pass123";

        Connection con = DriverManager.getConnection(url,user,password);//2 step--> connection the mysql url,user,password

        int roll_no=4;
        String name="buvanesh";
        String location ="mumbai";

        String sql="insert into Students_details values(?,?,?)";

        // Statement st = con.createStatement();//this is one method for query statement
        PreparedStatement st =con.prepareStatement(sql);//3 step--> prepare the statement in sql query

        st.setInt(1,roll_no);
        st.setString(2,name);
        st.setString(3,location);

       int val= st.executeUpdate();// 4 step --> execution process
        System.out.println(val+" one row affected");

        con.close();//5 step--> finally close the connection
        System.out.println("\nConnection established");
  /*

       ✅ Correct query this is curd operation like insert ,update,delete
        String sql = "insert into students_details values(4,'kumaran','kolkatha')";
        String sql = "update students_details set location='chennai' where roll_no=4";
        String sql = "delete from students_details where roll_no=4";
        ResultSet rs = st.executeQuery(sql);//executeQuery use to  only get the data in mysql  (select)

        while (rs.next()) {
            System.out.println(rs.getInt("roll_no") + " " +
                    rs.getString("name") + " " +
                    rs.getString("location"));
        }
         */
        // ✅ Always close resources
        //rs.close();
        //st.close();
        //con.close();
    }
}
