package Projects.Day9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;




public class StudentManagement {
    ArrayList<StudentManagement>ad=new ArrayList<>();
    private int id;
    private String name;
    private double mark;

    StudentManagement(){
        this.id=0;
        this.name="Unkown";
        this.mark=0;
    }
    StudentManagement(int id,String name,double mark){
        this.id=id;
        this.name=name;
        this.mark=mark;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    String getGrade(){
        if (getMark()>=90){
            return "A";
        } else if (getMark()>=80) {
            return "B";
        } else if (getMark()>=70) {
            return "C";
        } else if (getMark()>=60) {
            return "D";
        }else
            return "Fail";
    }

    public double getMark() {
        return mark;
    }

    public void setMark(double mark) {
        this.mark = mark;
    }
    Scanner sc=new Scanner(System.in);
    void addStudent(){
        System.out.print("Enter student id: ");
        int id=sc.nextInt();
        boolean exists = false;

        for (StudentManagement s : ad) {
            if (s.getId() == id) {
                exists = true;
                break;
            }

        }
        if (exists){
            System.out.println("Student ID already exists!");
        }
        else{
            sc.nextLine();
            System.out.print("Enter student name : ");
            String name=sc.nextLine();
            System.out.print("Enter student mark: ");
            double mark=sc.nextDouble();
            if (mark >= 0 && mark <= 100) {
                System.out.println("Valid marks");
                ad.add(new StudentManagement(id,name,mark));
            } else {
                System.out.println("Invalid marks");
            }


        }

    }

    void viewStudent(){
        for (StudentManagement sd:ad){
            System.out.println("Id : "+sd.getId()+"\tName : "+sd.getName()+"\tMarks : "+sd.getMark()+"\tGrade : "+sd.getGrade());
        }

    }
    void searchStudent(){
        System.out.println("Enter id : ");
        int searcid=sc.nextInt();
        boolean found=false;
        for (StudentManagement s:ad){
            if (s.getId()==searcid){

                System.out.println("Student found!");
                System.out.println("ID: " + s.getId());
                System.out.println("Name: " + s.getName());
                System.out.println("Marks: " + s.getMark());
                System.out.println("Grade : "+s.getGrade());

                found = true;
                break;
            }
        }
        if (!found){
            System.out.println("Student not found!");
        }

    }
    void updateMarks(){
        System.out.println("Enter student ID to update:");

        int updateId=sc.nextInt();
        boolean update=false;
        for(StudentManagement s:ad){
            if (updateId==s.getId()){
                System.out.println("Enter new marks :");
                double marks=sc.nextDouble();
                if (marks >= 0 && marks <= 100) {
                    s.setMark(marks);
                } else {
                    System.out.println("Invalid marks!");
                }

                System.out.println("Student found!");
                System.out.println("ID: " + s.getId());
                System.out.println("Name: " + s.getName());
                System.out.println("Marks: " + s.getMark());
                System.out.println("Grade : "+s.getGrade());
                update=true;

            }

        }
        if(!update){
            System.out.println("Student not found");
        }

    }
    void deleteStudent(){
        System.out.println("Enter student id :");
        int deleteId=sc.nextInt();
        boolean delete=false;
        Iterator<StudentManagement>a=ad.iterator();
        while (a.hasNext()){
            StudentManagement s= a.next();
            if (deleteId==s.getId()){
                a.remove();
                System.out.println("Deleted successfully");
                delete=true;
                break;
            }

        }
        if (!delete){
            System.out.println("Student not found!");
        }
        for (StudentManagement sd:ad){
            System.out.println("Id : "+sd.getId()+"\tName : "+sd.getName()+"\tMarks : "+sd.getMark()+"\tGrade : "+sd.getGrade());
        }


    }

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

     StudentManagement a=new StudentManagement();

        while(true){
            System.out.println("====Student Management System=====");
            System.out.println("1.Add Student");
            System.out.println("2.Display All Students");
            System.out.println("3.Search Student");
            System.out.println("4.Update Marks");
            System.out.println("5.Delete Student");
            System.out.println("6.Exit");
            System.out.print("Enter your choice :");
            int choice=sc.nextInt();
            switch (choice) {
                case 1->a.addStudent();
                case 2->a.viewStudent();
                case 3->a.searchStudent();
                case 4->a.updateMarks();
                case 5->a.deleteStudent();
                case 6->{
                    System.out.println("Exiting...");
                    return;
                }
                default-> System.out.println("Invalid choice!");
            }

        }
    }

}
