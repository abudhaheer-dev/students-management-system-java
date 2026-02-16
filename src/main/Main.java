package main;

import dao.StudentDAO;
import model.Student;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {



    public static void main(String[] args) throws SQLException {
        StudentDAO stre = new StudentDAO();

            Scanner sc = new Scanner(System.in);

            while (true){
                System.out.println("1.Add student(AS)\n2. view record(VR)\n3.search student(SS)\n4.update Details(UD)\n5.Delete Detail(DD)\n6.Exist");
                System.out.println("Enter your choice: ");
                int input = sc.nextInt();
                switch (input){
                    case 1:
                        String Name;
                        int Age;
                        String Id;
                        String aClass;
                        System.out.println(".............Enter Student Details...........");
                        System.out.println("Enter Student Name:");
                        Name = sc.next();
                        System.out.println("Enter Student Age: ");
                        Age = sc.nextInt();
                        System.out.println("Enter Student Id:");
                        Id = sc.next();
                        System.out.println("Enter Student Class:");
                        aClass = sc.next();
                        Student student = new Student(Name,Age,Id,aClass);
                        String Val= stre.addstudents(student);
                        System.out.println(Val + "rows/affected");
                        break;

                    case 2:
                        String details= stre.getstudentdetails();
                        System.out.println(details);
                        break;
                    case 3:
                        System.out.println("Enter Id :");
                        String searchId = sc.next();
                        String details1=stre.searchId(searchId);
                        break;
                    case 4:
                        System.out.println(".............Enter Student Details...........");
                        System.out.println("Enter Student Name:");
                        Name = sc.next();
                        System.out.println("Enter Student Age: ");
                        Age = sc.nextInt();
                        System.out.println("Enter Student Id:");
                        Id = sc.next();
                        System.out.println("Enter Student Class:");
                        aClass = sc.next();
                        String details2=stre.updateDetails(Name,Age,Id,aClass);
                        System.out.println(details2+"rows/affected");
                        System.out.println("successfully updated a record");
                        break;
                    case 5:
                        System.out.println("Enter Student Id:");
                        String Id1 = sc.next();
                        String val=stre.DeleteRecord(Id1);
                        System.out.println(val+"rows/affected");
                        break;
                    case 6:
                        sc.close();
                        System.out.println("Students Management System Conection Closed..........");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("invalid");
                        break;


            }

        }

    }
}