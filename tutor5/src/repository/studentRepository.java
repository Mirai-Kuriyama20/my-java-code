package repository;

import model.Student;
import util.DatabaseConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class studentRepository {
 DatabaseConnectionManager dcm = new DatabaseConnectionManager("java2N_sp26_sd21301","minh","123456");
  String find_All_Sql ="select * from students";
  String find_By_Id = "select * from students where id=?";
  String insert_sql = "insert into students(id,name,age)  values (?,?,?);";
  String update_sql = "update students set name=?,age=? where id=?";
  String delete_Sql ="delete from students where id=?";
  String find_By_Name_Sql ="select * from students where name like ?";

  public List<Student> findAll(){
      List<Student> students = new ArrayList<>();
      Connection connection = null;
      Statement statement = null;
      ResultSet resultSet = null;

      try {

          connection = dcm.getConnection();

          statement = connection.createStatement();

          resultSet = statement.executeQuery(find_All_Sql);

          while(resultSet.next()) {
              students.add(new Student(resultSet.getInt("id"),resultSet.getString("name"),resultSet.getInt("age")));
          }
                return students;
      } catch (Exception e) {

          e.printStackTrace();
      } finally {

          // close
          if (resultSet != null) {
              try {
                  resultSet.close();
              } catch (Exception ex) {
                  ex.printStackTrace();
              }
          }
          if (statement != null) {
              try {
                  statement.close();
              } catch (Exception ex) {
                  ex.printStackTrace();
              }
          }
          if (connection != null) {
              try {
                  connection.close();
              } catch (Exception ex) {
                  ex.printStackTrace();
              }
          }

      }return null;
    }
   public void insert(Student student) throws SQLException{
       Connection connection = null;
       PreparedStatement statement = null;
       ResultSet resultSet = null;

       try {

           connection = dcm.getConnection();


           statement = connection.prepareStatement(insert_sql);

           statement.setInt(1, student.getId());
           statement.setString(2, student.getName());
           statement.setInt(3,student.getAge());

           statement.executeUpdate();


       } catch (Exception e) {

           e.printStackTrace();
       } finally {

           // close
           if (resultSet != null) {
               try {
                   resultSet.close();
               } catch (Exception ex) {
                   ex.printStackTrace();
               }
           }
           if (statement != null) {
               try {
                   statement.close();
               } catch (Exception ex) {
                   ex.printStackTrace();
               }
           }
           if (connection != null) {
               try {
                   connection.close();
               } catch (Exception ex) {
                   ex.printStackTrace();
               }
           }

       }

   }
   public void update(Student student) throws SQLException{
       Connection connection = null;
       PreparedStatement statement = null;
       ResultSet resultSet = null;

       try {

           connection = dcm.getConnection();


           statement = connection.prepareStatement(update_sql);

           statement.setString(1,student.getName());
           statement.setInt(2, student.getAge());
           statement.setInt(3, student.getId());

           statement.executeUpdate();


       } catch (Exception e) {

           e.printStackTrace();
       } finally {

           // close
           if (resultSet != null) {
               try {
                   resultSet.close();
               } catch (Exception ex) {
                   ex.printStackTrace();
               }
           }
           if (statement != null) {
               try {
                   statement.close();
               } catch (Exception ex) {
                   ex.printStackTrace();
               }
           }
           if (connection != null) {
               try {
                   connection.close();
               } catch (Exception ex) {
                   ex.printStackTrace();
               }
           }
   }
  }
 public void delete(int id) throws SQLException{
     Connection connection = null;
     PreparedStatement statement = null;
     ResultSet resultSet = null;

     try {

         connection = dcm.getConnection();


         statement = connection.prepareStatement(delete_Sql);


         statement.setInt(1, id);

         statement.executeUpdate();


     } catch (Exception e) {

         e.printStackTrace();
     } finally {

         // close
         if (resultSet != null) {
             try {
                 resultSet.close();
             } catch (Exception ex) {
                 ex.printStackTrace();
             }
         }
         if (statement != null) {
             try {
                 statement.close();
             } catch (Exception ex) {
                 ex.printStackTrace();
             }
         }
         if (connection != null) {
             try {
                 connection.close();
             } catch (Exception ex) {
                 ex.printStackTrace();
             }
         }

     }
 }
 public List<Student> findById(int id)throws SQLException{
     List<Student> students = new ArrayList<>();
     Connection connection = null;
     PreparedStatement statement = null;
     ResultSet resultSet = null;

     try {

         connection = dcm.getConnection();


         statement = connection.prepareStatement(find_By_Id);

         statement.setInt(1, id);

         resultSet = statement.executeQuery();

         if (resultSet.next()) {
             students.add(new Student(resultSet.getInt("id"),resultSet.getString("name"),resultSet.getInt("age")));
                return students;
         }


     } catch (Exception e) {

         e.printStackTrace();
     } finally {

         // close
         if (resultSet != null) {
             try {
                 resultSet.close();
             } catch (Exception ex) {
                 ex.printStackTrace();
             }
         }
         if (statement != null) {
             try {
                 statement.close();
             } catch (Exception ex) {
                 ex.printStackTrace();
             }
         }
         if (connection != null) {
             try {
                 connection.close();
             } catch (Exception ex) {
                 ex.printStackTrace();
             }
         }

     }
     return null;
 }
    public List<Student> findByName(String name) throws SQLException{
        List<Student> students = new ArrayList<>();
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;

        try {

            connection = dcm.getConnection();


            statement = connection.prepareStatement(find_By_Name_Sql);


            statement.setString(1,"%"+ name +"%");

            resultSet = statement.executeQuery();
            while(resultSet.next()) {
                students.add(new Student(resultSet.getInt("id"),resultSet.getString("name"),resultSet.getInt("age")));
            }
            return students;

        } catch (Exception e) {

            e.printStackTrace();
        } finally {

            // close
            if (resultSet != null) {
                try {
                    resultSet.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
            if (statement != null) {
                try {
                    statement.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }

        }
        return null;
    }
   }//close

