package project;

import java.util.Scanner;
import java.io.*;
import java.util.Date;
public class Main {
    private static DBManager db = new DBManager();
    private static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        if (!db.isConnected()) {
            System.out.println("We couldn't connect to the database.");
            return;
        }
        
        System.out.println("Great! We're connected to the database.");
        
        while (true) {
            showMenu();
            String input = sc.nextLine();
            
            switch (input) {
                case "1": addStudent(); break;
                case "2": viewStudents(); break;
                case "3": updateStudent(); break;
                case "4": deleteStudent(); break;
                case "5": addResult(); break;
                case "6": viewResults(); break;
                case "7": saveToFile(); break;
                case "8": loadFromFile(); break;
                case "9": showStats(); break;
                case "0": exit(); break;
                default: System.out.println("That's not a valid option. Please try again.");
            }
        }
    }
    
    private static void showMenu() {
        System.out.println("\n══════════════════════════════════════");
        System.out.println("       STUDENT MANAGEMENT SYSTEM");
        System.out.println("══════════════════════════════════════");
        System.out.println("1. Add a new student");
        System.out.println("2. View all students");
        System.out.println("3. Update student information");
        System.out.println("4. Remove a student");
        System.out.println("5. Add exam results");
        System.out.println("6. View all results");
        System.out.println("7. Save data to file");
        System.out.println("8. Load data from file");
        System.out.println("9. View system statistics");
        System.out.println("0. Exit the system");
        System.out.println("══════════════════════════════════════");
        System.out.print(" Enter your choice: ");
    }
    
    
    private static void saveToFile() {
        try (PrintWriter writer = new PrintWriter("students.txt")) {
            Student[] students = db.getStudents();
            for (int i = 0; i < students.length; i++) {
                Student s = students[i];
                writer.println(s.getName() + "," + s.getRoll() + "," + s.getAge() + "," + s.getDept());
            }
            System.out.println("All student data has been saved successfully!");
        } catch (IOException e) {
            System.out.println("Sorry, we couldn't save your data: " + e.getMessage());
        }
    }
    
    private static void loadFromFile() {
        File file = new File("students.txt");
        if (!file.exists()) {
            System.out.println("We couldn't find the backup file. Make sure 'students.txt' exists.");
            return;
        }
        
        FileReader fr = null;

        try {
            fr = new FileReader(file);
            String line = "";
            int ch;
            int count = 0;

            while ((ch = fr.read()) != -1) {

                if (ch == '\n') {
                    String[] parts = line.split(",");

                    if (parts.length == 4) {
                        String name = parts[0];
                        String roll = parts[1];
                        int age = Integer.parseInt(parts[2]);
                        String dept = parts[3];

                        Student s = new Student(name, age, roll, dept);

                        if (db.getStudentByRoll(roll) == null) {
                            db.addStudent(s);
                            count++;
                        }
                    }
                    line = ""; 
                } else {
                    line = line + (char) ch;
                }
            }

            System.out.println("Successfully loaded " + count + " students from the backup file.");

        } catch (Exception e) {
            System.out.println("There was a problem loading the file.");
        }
        finally {
            try {
                if (fr != null) {
                    fr.close();
                }
            } catch (Exception e) {
            	 System.out.println("There was a problem loading the file.");
            }
        }
            
        }

    
    private static void addStudent() {
        System.out.println("\n➕ ADD A NEW STUDENT");
        System.out.print("Student's roll number: ");
        String roll = sc.nextLine();
        
        if (db.getStudentByRoll(roll) != null) {
            System.out.println("There's already a student with this roll number.");
            return;
        }
        
        System.out.print("Student's full name: ");
        String name = sc.nextLine();
        System.out.print("Student's age: ");
        int age = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Student's department: ");
        String dept = sc.nextLine();
        
        if (db.addStudent(new Student(name, age, roll, dept))) {
            System.out.println("Great! The student has been added to the system.");
        } else {
            System.out.println("We couldn't add the student. Please try again.");
        }
    }
    
    private static void viewStudents() {
        System.out.println("\n STUDENT DIRECTORY");
        Student[] students = db.getStudents();
        
        if (students.length == 0) {
            System.out.println("There are no students in the system yet.");
            return;
        }
        
        for (int i = 0; i < students.length; i++) {
            students[i].showInfo();
            System.out.println("────────────────────");
        }
        System.out.println("Total students: " + students.length);
    }
    
    private static void updateStudent() {
        System.out.println("\n  UPDATE STUDENT INFORMATION");
        System.out.print("Enter the student's roll number: ");
        String roll = sc.nextLine();
        
        Student s = db.getStudentByRoll(roll);
        if (s == null) {
            System.out.println("We couldn't find a student with that roll number.");
            return;
        }
        
        System.out.println("Current information: " + s.getName() + ", Age: " + s.getAge() + ", Department: " + s.getDept());
        System.out.print("New name (press Enter to keep current): ");
        String name = sc.nextLine();
        if (name.isEmpty()) name = s.getName();
        
        System.out.print("New age (press Enter to keep current): ");
        String ageInput = sc.nextLine();
        int age;

        if (ageInput.isEmpty()) {
            age = s.getAge();   
        } else {
        	System.out.print("enter new age");
            age =sc.nextInt(); 
        }
        
        System.out.print("New department (press Enter to keep current): ");
        String dept = sc.nextLine();
        if (dept.isEmpty()) dept = s.getDept();
        
        if (db.updateStudent(new Student(name, age, roll, dept))) {
            System.out.println("The student's information has been updated successfully.");
        } else {
            System.out.println("We couldn't update the student's information.");
        }
    }
    
    private static void deleteStudent() {
        System.out.println("\n  REMOVE A STUDENT");
        System.out.print("Enter the student's roll number: ");
        String roll = sc.nextLine();
        
        Student s = db.getStudentByRoll(roll);
        if (s == null) {
            System.out.println("We couldn't find a student with that roll number.");
            return;
        }
        
        System.out.println("You're about to remove: " + s.getName() + " (" + roll + ")");
        System.out.print("Are you sure you want to continue? (yes/no): ");
        String confirmation = sc.nextLine();
        
        if (confirmation.equalsIgnoreCase("yes") && db.deleteStudent(roll)) {
            System.out.println("The student has been removed from the system.");
        } else {
            System.out.println("The student was not removed.");
        }
    }
    

    private static void addResult() {
        System.out.println("\n ADD EXAM RESULTS");
        Student[] students = db.getStudents();
        
        if (students.length == 0) {
            System.out.println("You need to add students before you can enter results.");
            return;
        }
        
        System.out.println("Please select a student:");
        for (int i = 0; i < students.length; i++) {
            System.out.println((i + 1) + ". " + students[i].getName() + " (" + students[i].getRoll() + ")");
        }
        
        System.out.print("Enter the student's number: ");
        int index = sc.nextInt() - 1;
        sc.nextLine(); 
        
        if (index < 0 || index >= students.length) {
            System.out.println("That's not a valid selection.");
            return;
        }
        
        System.out.print("Course code: ");
        String code = sc.nextLine().toUpperCase();
        System.out.print("Marks obtained: ");
        int marks = sc.nextInt();
        sc.nextLine(); 
        
        Course course = db.getCourseByCode(code);
        if (course == null) {
            System.out.println("We couldn't find that course. Please check the course code.");
            return;
        }
        
        Result result = new Result(students[index], course, marks);
        if (db.addResult(result)) {
            System.out.println("The results have been recorded successfully.");
        } else {
            System.out.println("We couldn't save the results. Please try again.");
        }
    }
    
    private static void viewResults() {
        System.out.println("\n EXAM RESULTS");
        Result[] results = db.getResults();
        
        if (results.length == 0) {
            System.out.println("There are no results in the system yet.");
            return;
        }
        
        for (int i = 0; i < results.length; i++) {
            results[i].showResult();
            System.out.println("────────────────────");
        }
    }
    
      private static void showStats() {
        System.out.println("\n SYSTEM OVERVIEW");
        System.out.println("Total students: " + db.countStudents());
        System.out.println("Total exam results: " + db.countResults());
        System.out.println("────────────────────");
        
        File file = new File("students.txt");
        if (file.exists()) 
        {
            System.out.println("Backup file size: " + file.length() + " bytes");
            System.out.println("Last modified: " + new Date(file.lastModified()));
        } else {
            System.out.println("No backup file exists yet.");
        }
    }
    
  private static void exit() {
        System.out.print("\nWould you like to save your data before exiting? (yes/no): ");
        if (sc.nextLine().equalsIgnoreCase("yes")) {
            saveToFile();
        }
        
        db.close();
        System.out.println("Thank you for using the Student Management System. Goodbye!");
        System.exit(0);
    }
}