package org.example;

public class StudentManagerTest {
    public static void main(String[] args) {
        testAddStudent();
        testDeleteStudent();
        testEditStudent();
        System.out.println("✅ All tests passed!");
    }

    public static void testAddStudent() {
        StudentManager manager = new StudentManager();
        assert manager.addStudent(new Student("S001", "An", 8.0)) : "Add student failed";
        assert !manager.addStudent(new Student("S001", "An", 9.0)) : "Duplicate ID not detected";
    }

    public static void testDeleteStudent() {
        StudentManager manager = new StudentManager();
        manager.addStudent(new Student("S002", "Binh", 7.0));
        assert manager.deleteStudent("S002") : "Delete existing student failed";
        assert !manager.deleteStudent("S999") : "Delete non-existing student should return false";
    }

    public static void testEditStudent() {
        StudentManager manager = new StudentManager();
        manager.addStudent(new Student("S003", "Cuong", 6.0));
        assert manager.editStudent("S003", "Cuong Updated", 7.5) : "Edit existing student failed";
        assert !manager.editStudent("S999", "Name", 8.0) : "Edit non-existing student should return false";
    }
}
