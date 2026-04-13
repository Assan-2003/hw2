package com.example.hw2.db;

import com.example.hw2.entity.Student;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DBManager {

    private static int nextId = 9;

    @Getter
    private static List<Student> students = new ArrayList<>();

    static {
        // Инициализация тестовыми данными
        students.add(new Student(1L, "Ilyas", "Zhuanyshev", 88, "B"));
        students.add(new Student(2L, "Serik", "Erikov", 91, "A"));
        students.add(new Student(3L, "Erik", "Serikov", 65, "C"));
        students.add(new Student(4L, "Nurzhan", "Bolatov", 48, "F"));
        students.add(new Student(5L, "Partick", "Zuckerberg", 100, "A"));
        students.add(new Student(6L, "Sabina", "Assetova", 33, "F"));
        students.add(new Student(7L, "Madina", "Adletova", 77, "B"));
        students.add(new Student(8L, "Karina", "Serzhanova", 51, "D"));
    }

    public static List<Student> getAllStudents() {
        return students;
    }

    public static List<Student> searchStudents(String query) {
        if (query == null || query.isEmpty()) {
            return students;
        }
        String lowerQuery = query.toLowerCase();
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(lowerQuery) ||
                        s.getSurname().toLowerCase().contains(lowerQuery))
                .collect(Collectors.toList());
    }

    public static void addStudent(Student student) {
        student.setId((long) nextId);
        nextId++;
        student.setMark(calculateMark(student.getExam()));
        students.add(student);
    }

    public static Student getStudentById(Long id) {
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public static void deleteStudent(Long id) {
        students.removeIf(s -> s.getId().equals(id));
    }

    public static void updateStudent(Student updated) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(updated.getId())) {
                updated.setMark(calculateMark(updated.getExam()));
                students.set(i, updated);
                break;
            }
        }
    }

    private static String calculateMark(Integer exam) {
        if (exam >= 90) return "A";
        if (exam >= 80) return "B";
        if (exam >= 70) return "C";
        if (exam >= 60) return "D";
        return "F";
    }
}
