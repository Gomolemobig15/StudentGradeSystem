/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package grades;

public class StudentGradeSystem {
    public static void main(String[] args) {
        // Option A: use a 2D array (explicit 2D usage)
        String[] names = {"Raps", "Lunje", "Paso"};
        int[][] marks2D = {
            {80, 70, 90},
            {60, 65, 75},
            {85, 95, 88}
        };

        Student[] students = new Student[names.length];
        for (int i = 0; i < names.length; i++) {
            students[i] = new Student(names[i], marks2D[i]);
        }

        // Bubble sort by average (descending)
        for (int i = 0; i < students.length - 1; i++) {
            for (int j = 0; j < students.length - i - 1; j++) {
                if (students[j].getAverage() < students[j + 1].getAverage()) {
                    Student tmp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = tmp;
                }
            }
        }

        // Display report
        System.out.println("===== Student Grade Report =====");
        System.out.printf("%-10s%8s%8s%8s%10s\n", "Name", "Mark1", "Mark2", "Mark3", "Average");
        System.out.println("---------------------------------------------");
        for (Student s : students) s.displayStudent();
    }
}

