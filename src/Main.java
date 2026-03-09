import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        StudentDAO studentDAO=new StudentDAO();
        CourseDAO courseDAO=new CourseDAO();
        MarksDAO marksDAO=new MarksDAO();

        while(true){

            System.out.println("\n1.Add Student");
            System.out.println("2.View Students");
            System.out.println("3.Update Student");
            System.out.println("4.Delete Student");
            System.out.println("5.Add Course");
            System.out.println("6.View Courses");
            System.out.println("7.Delete Course");
            System.out.println("8.Add Mark");
            System.out.println("9.View Student Marks");
            System.out.println("10.Update Mark");
            System.out.println("11.Delete Mark");
            System.out.println("12.Exit");

            int choice=sc.nextInt();

            switch(choice){

                case 1:
                    System.out.println("First Name:");
                    String fn=sc.next();
                    System.out.println("Last Name:");
                    String ln=sc.next();
                    System.out.println("Email:");
                    String email=sc.next();
                    System.out.println("DOB(yyyy-mm-dd):");
                    String dob=sc.next();

                    studentDAO.addStudent(fn,ln,email,dob);
                    break;

                case 2:
                    studentDAO.getStudents();
                    break;

                case 3:
                    System.out.println("Student ID:");
                    int sid=sc.nextInt();
                    System.out.println("New Email:");
                    String newEmail=sc.next();

                    studentDAO.updateStudent(sid,newEmail);
                    break;

                case 4:
                    System.out.println("Student ID:");
                    studentDAO.deleteStudent(sc.nextInt());
                    break;

                case 5:
                    System.out.println("Course Name:");
                    String cname=sc.next();
                    System.out.println("Description:");
                    String desc=sc.next();

                    courseDAO.addCourse(cname,desc);
                    break;

                case 6:
                    courseDAO.getCourses();
                    break;

                case 7:
                    System.out.println("Course ID:");
                    courseDAO.deleteCourse(sc.nextInt());
                    break;

                case 8:
                    System.out.println("Student ID:");
                    int st=sc.nextInt();
                    System.out.println("Course ID:");
                    int cr=sc.nextInt();
                    System.out.println("Marks:");
                    float m=sc.nextFloat();

                    marksDAO.addMark(st,cr,m);
                    break;

                case 9:
                    System.out.println("Student ID:");
                    marksDAO.getStudentMarks(sc.nextInt());
                    break;

                case 10:
                    System.out.println("Student ID:");
                    int s=sc.nextInt();
                    System.out.println("Course ID:");
                    int c=sc.nextInt();
                    System.out.println("New Mark:");
                    float mk=sc.nextFloat();

                    marksDAO.updateMark(s,c,mk);
                    break;

                case 11:
                    System.out.println("Student ID:");
                    int s1=sc.nextInt();
                    System.out.println("Course ID:");
                    int c1=sc.nextInt();

                    marksDAO.deleteMark(s1,c1);
                    break;

                case 12:
                    System.exit(0);
            }
        }
    }
}
