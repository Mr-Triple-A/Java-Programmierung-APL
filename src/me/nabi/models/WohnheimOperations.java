package me.nabi.models;

public interface WohnheimOperations {
    void addStudent(Student student, boolean updateCSV);
    void removeStudent(Student student);
    String listStudents();
    String showAvailableRooms(String language);
}
