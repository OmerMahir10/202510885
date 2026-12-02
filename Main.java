import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;




class Main {
    // for keyboard operations
    static Scanner sc = new Scanner(System.in);
    static String name;
    static int rollNumber;
    static double marks;
    static Student student = new Student();
    static ArrayList<Student> arrStudent = new ArrayList<>();
    static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        int choice;
        int nOfStud;

        displayAppTitle();

        do {
            displayAppMenu();
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    // ask number of student
                    System.out.println("How many students you wanna register");
                    nOfStud = Integer.parseInt(sc.nextLine());

                    // read them from keyboard
                    for (int i = 0; i < nOfStud; i++) {
                        System.out.print("Enter student name ");
                        name = sc.nextLine();

                        System.out.print("Enter stud roll number ");
                        rollNumber = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter stud marks ");
                        marks = Double.parseDouble(sc.nextLine());

                        Student s = new Student(name, rollNumber, marks);
                        arrStudent.add(s);

                        // saving to a file
                        try {
                            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true));
                            writer.write(s.getStudName() + "," + s.getStudRollNumber() + "," + s.getStudMarks());
                            writer.newLine();
                            writer.close();
                        } catch (Exception e) {
                            System.out.println(e);
                        }

                        // try to read our students
                        if (i == (nOfStud - 1)) {
                            System.out.println("\t==Preview==");
                            for (int a = 0; a < arrStudent.size(); a++) {
                                System.out.println(
                                    arrStudent.get(a).getStudName() + " | " +
                                    arrStudent.get(a).getStudRollNumber() + " | " +
                                    arrStudent.get(a).getStudMarks()
                                );
                            }
                        }
                    }
                }
                case 2 -> {
                    System.out.println("\tLIST OF STUDENTS");
                    try {
                        BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
                        String line;
                        while ((line = reader.readLine()) != null) {
                            System.out.println(line);
                        }
                        reader.close();
                    } catch (Exception e) {
                        System.out.println(e);
                    }
                }
                default -> {
                    // Handle other menu choices or exit
                }
            }
        } while (choice != 0); // Adjust exit condition to match your menu
    }

    static void displayAppTitle() {
        System.out.println("=== Student Registration System ===");
    }

    static void displayAppMenu() {
        System.out.println("1. Register Students");
        System.out.println("2. List Students");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
    }
}
