import java.util.ArrayList;

public class StudentManager {

  private ArrayList<Student> students;

  public StudentManager(){
    students = new ArrayList<>();
  }


  public void addStudent(Student studentName){
    students.add(studentName);
    System.out.println("--- Student Added Successfully ---\n");
  }

  public void showStudents(){
    if(students.isEmpty()){
      System.out.println("There are no Students");
      return;
    }

    for(Student student : students){
      System.out.println(student);
    }
  }

  public Student searchById(String searchId) {
    for (Student student : students) {
      if (student.getId().equals(searchId)) {
        return student;
      }
    }
    return null;
  }

}
