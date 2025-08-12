package org.example;

import java.util.List;
import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        // Load initial data
        List<Student> initial = List.of(
                new Student("S001", "An", 4.5),
                new Student("S002", "Binh", 6.8),
                new Student("S003", "Cuong", 8.0),
                new Student("S004", "Dung", 5.4),
                new Student("S005", "Hoa", 7.3),
                new Student("S006", "An", 4.5),
                new Student("S007", "Binh", 6.8),
                new Student("S008", "Cuong", 8.0),
                new Student("S009", "Dung", 5.4),
                new Student("S010", "Hoa", 7.3),
                new Student("S011", "An", 4.5),
                new Student("S012", "Binh", 6.8),
                new Student("S013", "Cuong", 8.0),
                new Student("S014", "Dung", 5.4),
                new Student("S015", "Hoa", 7.3),
                new Student("S016", "An", 4.5),
                new Student("S017", "Binh", 6.8),
                new Student("S018", "Cuong", 8.0),
                new Student("S019", "Dung", 5.4),
                new Student("S020", "Hoa", 7.3),
                new Student("S021", "An", 4.5),
                new Student("S022", "Binh", 6.8),
                new Student("S023", "Cuong", 8.0),
                new Student("S024", "Dung", 5.4),
                new Student("S025", "Hoa", 7.3),
                new Student("S026", "An", 4.5),
                new Student("S027", "Binh", 6.8),
                new Student("S028", "Cuong", 8.0),
                new Student("S029", "Dung", 5.4),
                new Student("S030", "Hoa", 7.3),
                new Student("S031", "An", 4.5),
                new Student("S032", "Binh", 6.8),
                new Student("S033", "Cuong", 8.0),
                new Student("S034", "Dung", 5.4),
                new Student("S035", "Hoa", 7.3),
                new Student("S036", "An", 4.5),
                new Student("S037", "Binh", 6.8),
                new Student("S038", "Cuong", 8.0),
                new Student("S039", "Dung", 5.4),
                new Student("S040", "Hoa", 7.3),
                new Student("S041", "An", 4.5),
                new Student("S042", "Binh", 6.8),
                new Student("S043", "Cuong", 8.0),
                new Student("S044", "Dung", 5.4),
                new Student("S045", "Hoa", 7.3),
                new Student("S046", "An", 4.5),
                new Student("S047", "Binh", 6.8),
                new Student("S048", "Cuong", 8.0),
                new Student("S049", "Dung", 5.4),
                new Student("S050", "Hoa", 7.3),
                new Student("S051", "An", 4.5),
                new Student("S052", "Binh", 6.8),
                new Student("S053", "Cuong", 8.0),
                new Student("S054", "Dung", 5.4),
                new Student("S055", "Hoa", 7.3)
        );
        for (Student s : initial) manager.addStudent(s);

        boolean running = true;
        while (running) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Add student");
            System.out.println("2. Delete student");
            System.out.println("3. Update student");
            System.out.println("4. View all students");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException ex) {
                System.out.println("Invalid selection! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    String id = scanner.nextLine().trim();
                    if (manager.existsId(id)) {
                        System.out.println("This ID already exists. Cannot add.");
                        break;
                    }
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter score: ");
                    double score;
                    try {
                        score = Double.parseDouble(scanner.nextLine());
                    } catch (NumberFormatException ex) {
                        System.out.println("Error: Invalid score. Please enter a number.");
                        break;
                    }
                    manager.addStudent(new Student(id, name, score));
                    System.out.println("Student added successfully.");
                    break;

                case 2:
                    System.out.print("Enter ID to delete: ");
                    String idDel = scanner.nextLine().trim();
                    if (manager.deleteStudent(idDel)) {
                        System.out.println("Student deleted.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter ID to update: ");
                    String idUpdate = scanner.nextLine().trim();
                    Student found = manager.getStudentById(idUpdate);
                    if (found != null) {
                        System.out.print("New name: ");
                        String newName = scanner.nextLine();
                        System.out.print("New score: ");
                        double newScore;
                        try {
                            newScore = Double.parseDouble(scanner.nextLine());
                        } catch (NumberFormatException ex) {
                            System.out.println("Error: Invalid score.");
                            break;
                        }
                        manager.editStudent(idUpdate, newName, newScore);
                        System.out.println("Student updated.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    System.out.println("\n--- Student List ---");
                    manager.displayStudents();
                    break;

                case 5:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid selection!");
            }
        }

        // Sorting performance test
        Student[] forBubbleSort = manager.getAllStudentsArray();
        Student[] forMergeSort = manager.getAllStudentsArray();


        long startBubble = System.nanoTime();
        SortUtils.bubbleSort(forBubbleSort);
        long endBubble = System.nanoTime();

        long startMerge = System.nanoTime();
        SortUtils.mergeSort(forMergeSort, 0, forMergeSort.length - 1);
        long endMerge = System.nanoTime();


        Runtime rt = Runtime.getRuntime();



        System.gc();
        long memBeforeMerge = rt.totalMemory() - rt.freeMemory();
        SortUtils.mergeSort(manager.getAllStudentsArray(), 0, manager.getAllStudentsArray().length - 1);
        long memAfterMerge = rt.totalMemory() - rt.freeMemory();

        System.gc();
        long memBeforeBubble = rt.totalMemory() - rt.freeMemory();
        SortUtils.bubbleSort(manager.getAllStudentsArray());
        long memAfterBubble = rt.totalMemory() - rt.freeMemory();

        // Result


        System.out.println("\n--- Merge Sort Result ---");
        Arrays.stream(forMergeSort).forEach(System.out::println);
        System.out.println("⏱ Time: " + (endMerge - startMerge) + " ns");
        System.out.println("💾 Memory: " + (memAfterMerge - memBeforeMerge) + " bytes");

        System.out.println("\n--- Bubble Sort Result ---");
        Arrays.stream(forBubbleSort).forEach(System.out::println);
        System.out.println("⏱ Time: " + (endBubble - startBubble) + " ns");
        System.out.println("💾 Memory: " + (memAfterBubble - memBeforeBubble) + " bytes");
    }
}
