package org.example;

import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    public boolean addStudent(Student s) {
        if (existsId(s.getId())) return false;
        students.add(s);
        return true;
    }

    public boolean existsId(String id) {
        return students.stream().anyMatch(x -> x.getId().equalsIgnoreCase(id));
    }

    public boolean editStudent(String id, String newName, double newScore) {
        Student s = getStudentById(id);
        if (s == null) return false;
        s.setName(newName);
        s.setScore(newScore);
        return true;
    }

    public boolean deleteStudent(String id) {
        return students.removeIf(s -> s.getId().equalsIgnoreCase(id));
    }

    public Student getStudentById(String id) {
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    public Student[] getAllStudentsArray() {
        return students.toArray(new Student[0]);
    }

    public Student[] getSortedArrayByID() {
        Student[] array = getAllStudentsArray();
        if (array.length > 0) {
            SortUtils.mergeSort(array, 0, array.length - 1);
        }
        return array;
    }

    public void displayStudents() {
        students.forEach(System.out::println);
    }

    public Student searchStudentByIdBinary(String id) {
        Student[] sorted = getSortedArrayByID();
        int index = SearchUtils.binarySearch(sorted, id);
        return index != -1 ? sorted[index] : null;
    }
}