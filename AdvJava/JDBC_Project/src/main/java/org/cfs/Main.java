package org.cfs;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        StudentService stuService = new StudentService();

        int choice;
        do{
            System.out.println();
            System.out.println("-----------😉STUDENT MANAGEMENT SYSTEM😉-----------");

            System.out.println("Choose option from 1 to 6: ");
            System.out.println("1. Add Student");
            System.out.println("2. View all Student");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit the Application");

            System.out.println("Enter your choice : ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice){

                case 1:
                    System.out.println("Enter your id : ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Enter student name 😊: ");
                    String name = scanner.nextLine();

                    System.out.println("Enter student email 😊: ");
                    String email = scanner.nextLine();

                    System.out.println("Enter student course 😊: ");
                    String course = scanner.nextLine();

                    System.out.println("Enter student mark 😊: ");
                    double marks = scanner.nextDouble();
                    scanner.nextLine();

                    Student student = new Student( name, id , email , course , marks);
                    stuService.addStudent(student);
                    break;

                case 2:
                    stuService.viewAllStudent();
                    break;

                case 3:
                    System.out.println("Enter the student ID : ");
                    int searchId = scanner.nextInt();
                    stuService.searchStudent(searchId);
                    break;

                case 4:
                    scanner.nextLine();

                    System.out.println("So You Want to Update me 😒");

                    System.out.println("Enter new Id : ");
                    int newId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("So You Want to Update me 😒");
                    System.out.println("Enter new Name : ");
                    String newName = scanner.nextLine();

                    System.out.println("Enter new Email : ");
                    String newEmail = scanner.nextLine();

                    System.out.println("Enter new Course : ");
                    String newCourse = scanner.nextLine();

                    System.out.println("Enter new Marks : ");
                    double newMarks = scanner.nextDouble();


                    Student updatedStudent = new Student (newName, newEmail, newCourse, newMarks);
                    updatedStudent.setId(newId);
                    stuService.updateStudent(updatedStudent);
                    break;

                case 5:
                    System.out.println("Enter Delete id : ");
                    int deleteId = scanner.nextInt();
                    stuService.deleteStudent(deleteId);
                    break;

                case 6:
                    System.out.println("❤️❤️THANK YOU❤️❤️");
                    System.out.println("APPLICATION CLOSED");
                    break;

                default:
                    System.out.println("You Entered Wrong Choice 🤦‍♀️");

            }

        }while(choice!=6);
    }
}
