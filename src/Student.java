public class Student {

  private String id;
  private String studentName;
  private int age;
  private String course;

//  Constructor
  public Student(String id, String studentName, int age, String course){
    this.id = id;
    this.studentName = studentName;
    this.age = age;
    this.course = course;
  }

  public String getId(){
    return id;
  }

  public String getName(){
      return studentName;
  }

  public int getAge(){
    return age;
  }

  public String getCourse(){
    return course;
  }

  @Override
  public String toString() {
    return """
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     ID: %s | Student: %s | Age: %d | Course: %s
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~""".formatted(id, studentName, age, course);
  }

}
