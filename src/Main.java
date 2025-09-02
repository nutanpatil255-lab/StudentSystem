import java.util.*;
//----ABSTRACTION--------
interface DatabaseOperations {
    void addStudent(Student student);
    void viewStudents();
    void updateStudent(int id,String newCourse,double newMarks);
    void deleteStudent(int id);
}

//----INHERITANCE---------
class Person {
    private String name;
    private int age;
    public Person(String name,int age) {       //CONSRUCTOR
        this.name = name;
        this.age = age;
    }                                               //ENCAPSULATION
    public String getName() {                //GETTER AND SETTER USED HERE
        return name;
    }
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void displayInfo() {             //POLYMORPHISM
        System.out.println("NAME: " + name + " , AGE: " + age);
    }
}


class Student extends Person {
    private int studentId;
    private String course;
    private double marks;

    public Student(int studentId,String name,int age,String course,double marks) {
        super(name, age);
        this.studentId=studentId;
        this.course=course;
        this.marks=marks;
    }
    public int getStudentId() {
        return studentId;
    }
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getCourse() {
        return  course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    @Override
    public void displayInfo() {
        System.out.println("STUDENT ID: " + studentId + ", NAME: " + getName() + ", AGE: " +
                getAge() + ",COURSE: " + course + ",Marks: " + marks);
    }
}

class StudentDatabase implements DatabaseOperations {
    private Map<Integer,Student> studentRecords = new HashMap<>();

    @Override
    public void addStudent(Student student) {
        studentRecords.put(student.getStudentId(),student);
        System.out.println("Student ADDED Successfully");
    }

    @Override
    public void viewStudents() {
        if(studentRecords.isEmpty()) {
            System.out.println("No Students in the database");
            return;
        }
        System.out.println("------Student Records-----");
        for(Student s : studentRecords.values()) {
            s.displayInfo();
        }
    }
    @Override
    public void updateStudent(int id,String newCourse,double newMarks) {
        Student student = studentRecords.get(id);
        if(student != null) {
            student.setCourse(newCourse);
            student.setMarks(newMarks);
            System.out.println("STUDENT RECORDS UPDATED!");
        } else {
            System.out.println("STUDENT NOT FOUND");
        }
    }
    @Override
    public  void deleteStudent(int id) {
        if(studentRecords.remove(id) != null) {
            System.out.println("Student deleted Successfully");
        } else {
            System.out.println("Student not found!");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDatabase db = new StudentDatabase();
        int choice;

        do {
            System.out.println("\n==== STUDENT DATABASE SYSTEM");
            System.out.println("1.ADD Student");
            System.out.println("2.View Student");
            System.out.println("3.Update Student");
            System.out.println("4.Delete Student");
            System.out.println("5.Exit");
            System.out.println("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.println("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter Course: ");
                    String course = sc.nextLine();
                    System.out.println("Enter Marks: ");
                    double marks =sc.nextDouble();
                    Student s = new Student(id,name,age,course,marks);
                    db.addStudent(s);
                    break;

                case 2 :
                    db.viewStudents();
                    break;

                case 3 :
                    System.out.println("Enter StudentId to Update");
                    int updatedId = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter new Course");
                    String newCourse = sc.nextLine();
                    System.out.println("Enter new Marks");
                    double newMarks = sc.nextDouble();
                    db.updateStudent(updatedId,newCourse,newMarks);
                    break;

                case 4 :
                    System.out.println("Enter StudentId tp delete");
                    int deletedId = sc.nextInt();
                    db.deleteStudent(deletedId);
                    break;
                case 5 :
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 5);
        sc.close();
    }
}