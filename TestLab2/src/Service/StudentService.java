package Service;

import Entity.Student;
import repository.StudentRepository;

import java.util.List;

public class StudentService {
   private StudentRepository repo = new StudentRepository();

   //1
    public List<Student> findAll(){
        return repo.findAll();
    }
    //3
    public void create(Student student) throws Exception{
        repo.create(student);
    }
    //4
    public void update(Student student) throws Exception{
        repo.update(student);
    }
    public List<Student> findById(int id) throws Exception{
        return repo.findById(id);
    }
    public void delete(int id) throws Exception{
         repo.delete(id);
    }
}
