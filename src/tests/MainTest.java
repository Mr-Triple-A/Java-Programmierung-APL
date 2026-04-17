package tests;

import static org.junit.Assert.*;

import java.util.List;

import org.junit.Test;

import me.nabi.models.Student;
import me.nabi.models.Studentenwohnheim1;

public class MainTest {
    @Test
    public void testAddStudent() {
        Studentenwohnheim1 wohnheim1 = new Studentenwohnheim1();
        Student student = new Student("John Doe", 12345, "Studentenwohnheim1: Hochschulstrasse 48", 1);
        wohnheim1.addStudent(student, false); //dont saveToFile

        assertEquals(1, wohnheim1.getStudents().size()); //size der liste ist 1 geworden nach dem adden
        assertEquals(student, wohnheim1.getStudents().get(0)); // der student auf index(0) ist gleich der neu hinzugefügte student
    }

    @Test
    public void testRemoveStudent() {
        Studentenwohnheim1 wohnheim1 = new Studentenwohnheim1();
        Student student = new Student("John Doe", 12345, "Studentenwohnheim1: Hochschulstrasse 48", 1);
        wohnheim1.addStudent(student, false);
        wohnheim1.removeStudent(student);

        assertEquals(0, wohnheim1.getStudents().size()); //size unser arraylist ist wieder 0 nach dem löschen der Student
    }

    @Test
    public void testListStudents() {
        Studentenwohnheim1 wohnheim1 = new Studentenwohnheim1();
        Student student1 = new Student("Alice", 11111, "Studentenwohnheim1: Hochschulstrasse 48", 1);
        Student student2 = new Student("Bob", 22222, "Studentenwohnheim1: Hochschulstrasse 48", 2);
        wohnheim1.addStudent(student1, false);
        wohnheim1.addStudent(student2, false);

        String studentList = wohnheim1.listStudents();
        assertTrue(studentList.contains("Alice"));
        assertTrue(studentList.contains("Bob"));
    }
    
    @Test
    public void testSortStudentsByName() {
        Studentenwohnheim1 wohnheim1 = new Studentenwohnheim1();
        Student student1 = new Student("Charlie", 33333, "Studentenwohnheim1: Hochschulstrasse 48", 1);
        Student student2 = new Student("Alice", 11111, "Studentenwohnheim1: Hochschulstrasse 48", 1);
        Student student3 = new Student("Bob", 22222, "Studentenwohnheim1: Hochschulstrasse 48", 1);

        wohnheim1.addStudent(student1, false);
        wohnheim1.addStudent(student2, false);
        wohnheim1.addStudent(student3, false);

        wohnheim1.sortStudentsByName();

        List<Student> students = wohnheim1.getStudents();
        assertEquals("Alice", students.get(0).getName());
        assertEquals("Bob", students.get(1).getName());
        assertEquals("Charlie", students.get(2).getName());
    }
    

}

	