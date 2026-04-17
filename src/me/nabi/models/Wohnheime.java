package me.nabi.models;

import me.nabi.Constants;

import javax.swing.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public abstract class Wohnheime implements WohnheimOperations {
    protected List<Student> students = new ArrayList<>();

    public void sortStudents() {
        students.sort((s1, s2) -> s1.getMatrikelnummer() - s2.getMatrikelnummer());
    }


    public void addStudent(Student student, boolean saveToFile) {
    	 if (!students.contains(student)) {
    	        students.add(student);
    	        if (saveToFile) {
    	            saveStudentToCSV(student);
    	        }
    	    } else {
    	        JOptionPane.showMessageDialog(null, "Student already exists.");
    	    }
    }

    public void removeStudent(Student student) {
        students.remove(student);
        saveStudentsToCSV();
    }

    public List<Student> getStudents() {
        return students;
    }
    
    public void sortStudentsByName() {
        students.sort((s1, s2) -> s1.getName().compareTo(s2.getName()));
    }

    public String listStudents() {
        StringBuilder sb = new StringBuilder();
        for (Student student : students) {
            sb.append(student).append("\n");
        }
        return sb.toString();
    }


    private void saveStudentsToCSV() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(Constants.FilePath))) {
            for (Student student : students) {
                writer.write(student.getName() + ";" + student.getMatrikelnummer() + ";" + student.getWohnheim() + ";" + student.getZimmertyp());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void saveStudentToCSV(Student student) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(Constants.FilePath, true))) {
            writer.write(student.getName() + ";" + student.getMatrikelnummer() + ";" + student.getWohnheim() + ";" + student.getZimmertyp());
            writer.newLine();
        } catch (IOException e) {
        	 JOptionPane.showMessageDialog(null, "Error saving student data: " + e.getMessage());
        }
    }
}
