import java.util.Scanner;

public class Main {
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    StudentManager manager = new StudentManager();

    System.out.println("""
      ~~~~~~~~~~~~~~~~~~~~~~~~~
      Student Management System
      ~~~~~~~~~~~~~~~~~~~~~~~~~""");

    boolean mainMenuRunning = true;

    while(mainMenuRunning){System.out.println("1. Add Student");
      System.out.println("2. Display All Students");
      System.out.println("3. Search Student by ID");
      System.out.println("4. Exit Program");

      System.out.print("Choose an Option: ");
      int choice = scanner.nextInt();
      scanner.nextLine();

      switch(choice){
        case 1:
          System.out.print("\nEnter ID: ");
          String id = scanner.nextLine();

          System.out.print("Enter Name: ");
          String studentName = scanner.nextLine().toUpperCase();

          System.out.print("Enter Age: ");
          int age = scanner.nextInt();
          scanner.nextLine();

          System.out.print("Enter Course: ");
          String course = scanner.nextLine().toUpperCase();

          Student student = new Student(id, studentName, age, course);
          manager.addStudent(student);
          break;

        case 2:
          manager.showStudents();
          break;

        case 3:
          System.out.print("Enter ID: ");
          String searchId = scanner.nextLine();

          Student foundStudent = manager.searchById(searchId);
          if(foundStudent != null){
            System.out.println("\n--- Student found ---");
            System.out.println(foundStudent + "\n");
          }
          else{
            System.out.println("\n--- Student not found ---\n");
          }
          break;

        case 4:
          mainMenuRunning = false;
          System.out.println("\n--- Exiting Program ---");
          break;
      }
    }

    scanner.close();
  }
}
