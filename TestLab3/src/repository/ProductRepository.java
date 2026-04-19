package repository;

import entity.Product;
import util.DatabaseConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository {
    DatabaseConnectionManager dcm = new DatabaseConnectionManager("java2N_sp26_sd21301","minh","123456");
    String find_All_Sql ="select * from products";
    String find_By_Id_Sql="select * from products where id=?";
    String add_Sql ="insert into products(id,name,price) values(?,?,?)";
    String update_Sql="update products set name=?,price=? where id=?";
    String delete_Sql ="delete from products where id=?";
    String find_By_Name_Sql="select * from products where name like ?";
    public List<Product> findAll(){
        List<Product> products = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        try{
            connection = dcm.getConnection();
            statement = connection.createStatement();
            resultSet = statement.executeQuery(find_All_Sql);

            while(resultSet.next()){
                products.add(new Product(resultSet.getInt("id"),resultSet.getString("name"),resultSet.getInt("price")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if(connection != null){
            try{
                connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            }
            if(statement != null){
                try{
                    statement.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            if(resultSet !=null){
                try{
                    resultSet.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
    return products;}

    public List<Product> findById(int id) throws Exception {
        List<Product> products = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            connection = dcm.getConnection();
            preparedStatement = connection.prepareStatement(find_By_Id_Sql);
            preparedStatement.setInt(1, id);
            resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                products.add(new Product(resultSet.getInt("id"), resultSet.getString("name"), resultSet.getInt("price")));
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
        if(connection!=null){
            try{
                connection.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        if(preparedStatement!=null){
            try{
                preparedStatement.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        if(resultSet !=null){
            try{
                resultSet.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        }
    return products; }
    public void addproduct(Product product) throws Exception{
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try{
            connection = dcm.getConnection();
             preparedStatement =connection.prepareStatement(add_Sql);
             preparedStatement.setInt(1,product.getId());
             preparedStatement.setString(2,product.getName());
             preparedStatement.setInt(3,product.getPrice());

            preparedStatement.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(connection != null){
                try{
                    connection.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            if(preparedStatement !=null){
                try{
                    preparedStatement.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            if(resultSet !=null){
                try{
                    resultSet.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
    }
    public void update(Product product) throws Exception{
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try{
            connection = dcm.getConnection();
            preparedStatement = connection.prepareStatement(update_Sql);
            preparedStatement.setString(1,product.getName());
            preparedStatement.setInt(2,product.getPrice());
            preparedStatement.setInt(3,product.getId());

            preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            if(connection!= null){
                try{
                    connection.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            if(preparedStatement !=null){
                try{
                    preparedStatement.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            if(resultSet !=null){
                try{
                 resultSet.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
    }
    public void delete(int id) throws Exception{
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try{
            connection = dcm.getConnection();
            preparedStatement = connection.prepareStatement(delete_Sql);
            preparedStatement.setInt(1,id);
            preparedStatement.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if (connection != null){
                try{
                connection.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            if(preparedStatement !=null){
                try{
                    preparedStatement.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if(resultSet !=null){
                try{
                    resultSet.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
    }
    public List<Product> findByName(String name) throws Exception{
        List<Product> products = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try{
            connection=  dcm.getConnection();
            preparedStatement =connection.prepareStatement(find_By_Name_Sql);
            preparedStatement.setString(1,"%"+name+"%");
            resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
            products.add(new Product(resultSet.getInt("id"),resultSet.getString("name"),resultSet.getInt("price")));
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if (connection != null){
                try{
                    connection.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            if(preparedStatement != null){
                try{
                    preparedStatement.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            if(resultSet != null){
                try{
                    resultSet.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
   return products; }
}
