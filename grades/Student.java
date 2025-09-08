/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package grades;

public class Student extends Person {
    private final int[] marks;     // marks for subjects
    private double average;

    public Student(String name, int[] marks) {
        super(name);
        this.marks = marks.clone(); // copy marks
        calculateAverage(); // calculate when created
    }
    
// method to calculate
    private void calculateAverage() {
        int sum = 0;
        for (int m : marks) sum += m;
        this.average = (double) sum / marks.length;
    }

    public double getAverage() {
        return average;
    }

    public int[] getMarks() {
        return marks.clone();
    }
// method to display student information
    public void displayStudent() {
        System.out.printf("%-10s", getName());
        for (int mark : marks) {
            System.out.printf("%8d", mark);
        }
        System.out.printf("%10.2f\n", average);
    }
}

