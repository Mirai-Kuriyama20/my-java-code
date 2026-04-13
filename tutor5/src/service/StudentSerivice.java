package service;

import model.Student;
import repository.studentRepository;

import java.util.List;

public class StudentSerivice {
     studentRepository repo = new studentRepository();

     public List<Student> findAll(){
         return repo.findAll();
     }
     public void insert(Student student) throws Exception{
         if(student.getAge()<15){
            throw new Exception("Age must greater 15");
         }
        repo.insert(student);
     }
     public void update(Student student) throws Exception {
         repo.update(student);
     }
public void delete(int id) throws Exception{
         repo.delete(id);
}
public List<Student> findById(int id) throws Exception{
         if(id<=0){
             System.out.println("the id can't be zero");
         }
         return repo.findById(id);
}
public List<Student> findByName(String name) throws Exception{
    return repo.findByName(name);
}
}
