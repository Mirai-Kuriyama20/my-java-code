package JDBC;
import java.sql.*;

public class JdbcMain {

    public static void main(String[] args) {
        try{
            Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://127.0.0.1:3306/Data_Demo_Java",
                    "root",
                    "MyPass123!"
            );
            Statement statement = connection.createStatement();
            ResultSet resultSet =statement.executeQuery("select ho_ten,dia_chi,id,ngay_sinh from sinh_vien");
            while(resultSet.next()){
                System.out.println(resultSet.getInt("id"));
                System.out.println(resultSet.getString("ho_ten"));
               System.out.println(resultSet.getDate("ngay_sinh"));
                System.out.println(resultSet.getString("dia_chi"));
            }
        }catch(SQLException e){
            e.printStackTrace();
        }

}
}
