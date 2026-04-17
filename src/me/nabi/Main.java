package me.nabi;

import me.nabi.models.Student;
import me.nabi.models.Studentenwohnheim1;
import me.nabi.models.Studentenwohnheim2;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;


/**
 * Die Main-Klasse dient als Einstiegspunkt für die Studentenverwaltungsanwendung.
 * Sie bietet Methoden zum Verwalten von Studenten in zwei Wohnheimen, 
 * einschließlich Hinzufügen, Suchen, Entfernen und Auflisten von Studenten sowie Anzeigen verfügbarer Zimmer.
 */
public class Main {
    private static final Studentenwohnheim1 wohnheim1 = new Studentenwohnheim1();
    private static final Studentenwohnheim2 wohnheim2 = new Studentenwohnheim2();

    private static String language = "Deutsch"; // Default language
    /**
     * Gibt die aktuelle Spracheinstellung zurück.
     *
     * @return die aktuelle Sprache als String.
     */
    public static String getLanguage() {
        return language;
    }
    /**
     * Die Main-Methode, die die Studentenverwaltungsanwendung ausführt.
     *
     * @param args Kommandozeilenargumente .
     */

    public static void main(String[] args) {
        selectLanguage();
        readStudentsFromCSV();

        while (true) {
            String[] options = getOptions();
            int choice = JOptionPane.showOptionDialog(null, getMessage("choose_option"), // Message, which will be displayed
                    getMessage("title"), // Title
                    JOptionPane.DEFAULT_OPTION, // no options
                    JOptionPane.INFORMATION_MESSAGE, // type of Message: Information
                    null, // no Icon
                    options, // our defined options from options array
                    options[0]); // Start with the first option
            switch (choice) {
                case 0:
                    addStudent();
                    break;
                case 1:
                    searchStudent();
                    break;
                case 2:
                    removeStudent();
                    break;
                case 3:
                    listStudents();
                    break;
                case 4:
                    showAvailableRooms();
                    break;
                case 5:
                    wohnheim1.sortStudentsByName();
                    wohnheim2.sortStudentsByName();
                    break;
                case 6:
                    System.exit(0);
            }
        }
    }
    /**
     * Fordert den Benutzer auf, eine Sprache für die Anwendung auszuwählen.
     * Die Standardsprache ist Deutsch, wenn keine Auswahl getroffen wird.
     */
    private static void selectLanguage() {
        String[] languages = {"Deutsch", "English"};
        language = (String) JOptionPane.showInputDialog(null, "Wählen Sie die Sprache / Select the language", "Sprachauswahl / Language Selection", JOptionPane.QUESTION_MESSAGE, null, languages, languages[0]);
        if (language == null) {
            language = "Deutsch"; // Default to Deutsch if no selection
        }
    }
    /**
     * Gibt ein Array von Optionsstrings basierend auf der aktuellen Spracheinstellung zurück.
     *
     * @return ein Array von Optionen als Strings.
     */
    private static String[] getOptions() {
        if ("English".equals(language)) {
            return new String[]{"Add Student", "Search Student", "Remove Student", "Show Student List", "Show Available Rooms", Main.getMessage("sort_by_name"), "Exit"};
        } else {
            return new String[]{"Student hinzufügen", "Student suchen", "Student entfernen", "Liste der Studenten", "Anzahl freie Zimmern", Main.getMessage("sort_by_name"), "Beenden"};
        }
    }
    /**
     * Gibt eine lokalisierte Nachricht basierend auf dem bereitgestellten Schlüssel und der aktuellen Spracheinstellung zurück.
     *
     * @param key der Schlüssel für die gewünschte Nachricht.
     * @return die lokalisierte Nachricht als String.
     */
    public static String getMessage(String key) {
        if ("English".equals(language)) {
            switch (key) {
                case "choose_option":
                    return "Choose an option";
                case "title":
                    return "Student Management";
                case "name_prompt":
                    return "Enter the student's name:";
                case "name_error":
                    return "Name cannot be empty";
                case "name_invalid":
                    return "Invalid name. The name cannot be a number.";
                case "matrikel_prompt":
                    return "Enter the student's matriculation number:";
                case "matrikel_error":
                    return "Matriculation number cannot be empty.";
                case "matrikel_invalid":
                    return "Invalid matriculation number.";
                case "dorm_prompt":
                    return "Choose the dormitory";
                case "room_prompt":
                    return "Choose the room type";
                case "student_added":
                    return "Student has been added.";
                case "student_search_prompt":
                    return "Enter the name of the student you are looking for:";
                case "student_found":
                    return "Student found: ";
                case "student_not_found":
                    return "Student not found.";
                case "student_remove_prompt":
                    return "Enter the name of the student you want to remove:";
                case "student_removed":
                    return "Student has been removed.";
                case "student_list_title":
                    return "List of Students";
                case "available_rooms_title":
                    return "Number of Available Rooms";
                case "room_type":
                    return "Room Type";
                case "matriculation_number":
                    return "Matriculation Number";
                case "dormitory":
                    return "Dormitory";
                case "single_room":
                    return "Single Room";
                case "double_room":
                    return "Double Room";
                case "sort_by_name":
                    return "Sort by Name";
                case "sort_by_matriculation_number":
                    return "Sort by Matriculation Number";
                default:
                    return "";
            }
        } else {
            switch (key) {
                case "choose_option":
                    return "Wählen Sie eine Option";
                case "title":
                    return "Studentenverwaltung";
                case "name_prompt":
                    return "Geben Sie den Namen des Studenten ein:";
                case "name_error":
                    return "Name darf nicht leer sein";
                case "name_invalid":
                    return "Ungültiger Name. Der Name darf keine Zahl sein.";
                case "matrikel_prompt":
                    return "Geben Sie die Matrikelnummer des Studenten ein:";
                case "matrikel_error":
                    return "Matrikelnummer darf nicht leer sein.";
                case "matrikel_invalid":
                    return "Ungültige Matrikelnummer.";
                case "dorm_prompt":
                    return "Wählen Sie das Wohnheim";
                case "room_prompt":
                    return "Wählen Sie den Zimmertyp";
                case "student_added":
                    return "Student wurde hinzugefügt.";
                case "student_search_prompt":
                    return "Geben Sie den Namen des Studenten ein, den Sie suchen:";
                case "student_found":
                    return "Student gefunden: ";
                case "student_not_found":
                    return "Student nicht gefunden.";
                case "student_remove_prompt":
                    return "Geben Sie den Namen des Studenten ein, den Sie entfernen möchten:";
                case "student_removed":
                    return "Student wurde entfernt.";
                case "student_list_title":
                    return "Liste der Studenten";
                case "available_rooms_title":
                    return "Anzahl freie Zimmer";
                case "room_type":
                    return "Zimmertyp";
                case "matriculation_number":
                    return "Matrikelnummer";
                case "dormitory":
                    return "Wohnheim";
                case "single_room":
                    return "Einzelzimmer";
                case "double_room":
                    return "Doppelzimmer";
                case "sort_by_name":
                    return "Nach Name sortieren";
                case "sort_by_matriculation_number":
                    return "Nach Matrikelnummer sortieren";
                default:
                    return "";
            }
        }
    }

    /**
     * Konvertiert eine Zimmer-ID in ihre entsprechende Beschreibung.
     *
     * @param id die Zimmer-ID.
     * @return die Beschreibung des Zimmers.
     */
    public static String RoomIdToStr(Integer id) {
        if (id == 1) {
            return Main.getMessage("single_room");
        } else {
            return Main.getMessage("double_room");
        }
    }
    /**
     * Gibt ein Array von Wohnheim-Optionen basierend auf der aktuellen Spracheinstellung zurück.
     *
     * @return ein Array von Wohnheim-Optionen als Strings.
     */
    private static String[] getDormOptions() {
        if ("English".equals(language)) {
            return new String[]{"Dormitory 1: Hochschulstrasse 48", "Dormitory 2: Hochschulstrasse 46"};
        } else {
            return new String[]{"Studentenwohnheim1: Hochschulstrasse 48", "Studentenwohnheim2: Hochschulstrasse 46"};
        }
    }

    /**
     * Gibt ein Array von Zimmertyp-Optionen basierend auf der aktuellen Spracheinstellung zurück.
     *
     * @return ein Array von Zimmertyp-Optionen als Strings.
     */
    private static String[] getRoomOptions() {
        if ("English".equals(language)) {
            return new String[]{"Single Room", "Double Room"};
        } else {
            return new String[]{"Einzelzimmer", "Doppelzimmer"};
        }
    }

    /**
     * Liest Studenten aus einer CSV-Datei und fügt sie dem entsprechenden Wohnheim hinzu.
     */
    private static void readStudentsFromCSV() {
        try (BufferedReader reader = new BufferedReader(new FileReader(Constants.FilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] fields = line.split(";");
                if (fields.length == 4) {
                    String name = fields[0];
                    int matrikelnummer = Integer.parseInt(fields[1]);
                    String wohnheim = fields[2];
                    Integer zimmertyp = Integer.parseInt(fields[3]);

                    Student student = new Student(name, matrikelnummer, wohnheim, zimmertyp);
                    if (wohnheim.equals("Studentenwohnheim1: Hochschulstrasse 48") || wohnheim.equals("Dormitory 1: Hochschulstrasse 48")) {
                        wohnheim1.addStudent(student, false);
                    } else {
                        wohnheim2.addStudent(student, false);
                    }
                }
            }
        } catch (FileNotFoundException e) {
            // Handle file not found exception
            if ("English".equals(language)) {
                JOptionPane.showMessageDialog(null, "File not found", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "File wurde nicht gefunden", "Fehler", JOptionPane.ERROR_MESSAGE);
            }
        } catch (IOException e) {
        	JOptionPane.showMessageDialog(null, "es gibt ein Problem", "Fehler", JOptionPane.ERROR_MESSAGE);
        	// e.printStackTrace();
        }
    }
    /**
     * Fügt einen Studenten dem entsprechenden Wohnheim basierend auf Benutzereingaben hinzu.
     */
    private static void addStudent() {
        String name;
        boolean validName = false;

        do {
            name = JOptionPane.showInputDialog(getMessage("name_prompt"));
            if (name == null) return; // Handle cancellation
            if (name == null || name.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, getMessage("name_error"));
            } else {
                try {
                    Integer.parseInt(name);
                    JOptionPane.showMessageDialog(null, getMessage("name_invalid"));
                } catch (NumberFormatException e) {
                    validName = true;
                }
            }
        } while (!validName);

        String matrikelnummerStr;
        int matrikelnummer = -1;
        boolean validMatrikelnummer = false;

        do {
            matrikelnummerStr = JOptionPane.showInputDialog(getMessage("matrikel_prompt"));
            if (matrikelnummerStr == null) return; // Handle cancellation
            if (matrikelnummerStr == null || matrikelnummerStr.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, getMessage("matrikel_error"));
            } else {
                try {
                    matrikelnummer = Integer.parseInt(matrikelnummerStr);
                    validMatrikelnummer = true;
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, getMessage("matrikel_invalid"));
                }
            }
        } while (!validMatrikelnummer);

        String[] dormOptions = getDormOptions();
        String wohnheim = (String) JOptionPane.showInputDialog(null, getMessage("dorm_prompt"), "Wohnheim Auswahl", JOptionPane.QUESTION_MESSAGE, null, dormOptions, dormOptions[0]);
        String[] zimmerOptions = getRoomOptions();
        String zimmerTypStr = (String) JOptionPane.showInputDialog(null, getMessage("room_prompt"), "Zimmer Auswahl", JOptionPane.QUESTION_MESSAGE, null, zimmerOptions, zimmerOptions[0]);
        Integer zimmerTyp = 2;
        if (zimmerTypStr.equals("Single Room") || zimmerTypStr.equals("Einzelzimmer")) {
            zimmerTyp = 1;
        } else {

        }

        Student student = new Student(name, matrikelnummer, wohnheim, zimmerTyp);

        if (wohnheim.equals("Studentenwohnheim1: Hochschulstrasse 48") || wohnheim.equals("Dormitory 1: Hochschulstrasse 48")) {
            wohnheim1.addStudent(student, true);
        } else {
            wohnheim2.addStudent(student, true);
        }

        JOptionPane.showMessageDialog(null, getMessage("student_added"));
    }

    /**
     * Sucht nach einem Studenten anhand seines Namens und zeigt seine Informationen an, falls gefunden.
     */
    private static void searchStudent() {
        String name = JOptionPane.showInputDialog(getMessage("student_search_prompt"));
        if (name == null) return; // Handle cancellation
        if (name == null || name.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, getMessage("name_error"));
            return;
        }
        String matrikelnummerStr;
        int matrikelnummer = -1;
        boolean validMatrikelnummer = false;

        do {
            matrikelnummerStr = JOptionPane.showInputDialog(getMessage("matrikel_prompt"));
            if (matrikelnummerStr == null) return; // Handle cancellation
            if (matrikelnummerStr == null || matrikelnummerStr.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, getMessage("matrikel_error"));
            } else {
                try {
                    matrikelnummer = Integer.parseInt(matrikelnummerStr);
                    validMatrikelnummer = true;
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, getMessage("matrikel_invalid"));
                }
            }
        } while (!validMatrikelnummer);

        for (Student student : wohnheim1.getStudents()) {
            if (student.getName().equalsIgnoreCase(name) && student.getMatrikelnummer() == matrikelnummer) {
                JOptionPane.showMessageDialog(null, getMessage("student_found") + student);
                return;
            }
        }

        for (Student student : wohnheim2.getStudents()) {
            if (student.getName().equalsIgnoreCase(name) && student.getMatrikelnummer() == matrikelnummer) {
                JOptionPane.showMessageDialog(null, getMessage("student_found") + student);
                return;
            }
        }
        JOptionPane.showMessageDialog(null, getMessage("student_not_found"));
    }
    /**
     * Entfernt einen Studenten aus den Wohnheimen basierend auf seinem Namen.
     */
    private static void removeStudent() {
        String name = JOptionPane.showInputDialog(getMessage("student_search_prompt"));
        if (name == null) return; // Handle cancellation
        if (name == null || name.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, getMessage("name_error"));
            return;
        }
        String matrikelnummerStr;
        int matrikelnummer = -1;
        boolean validMatrikelnummer = false;

        do {
            matrikelnummerStr = JOptionPane.showInputDialog(getMessage("matrikel_prompt"));
            if (matrikelnummerStr == null) return; // Handle cancellation
            if (matrikelnummerStr == null || matrikelnummerStr.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, getMessage("matrikel_error"));
            } else {
                try {
                    matrikelnummer = Integer.parseInt(matrikelnummerStr);
                    validMatrikelnummer = true;
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, getMessage("matrikel_invalid"));
                }
            }
        } while (!validMatrikelnummer);

        for (Student student : wohnheim1.getStudents()) {
            if (student.getName().equalsIgnoreCase(name) && student.getMatrikelnummer() == matrikelnummer) {
                wohnheim1.removeStudent(student);
                JOptionPane.showMessageDialog(null, getMessage("student_removed"));
                return;
            }
        }

        for (Student student : wohnheim2.getStudents()) {
            if (student.getName().equalsIgnoreCase(name) && student.getMatrikelnummer() == matrikelnummer) {
                wohnheim2.removeStudent(student);
                JOptionPane.showMessageDialog(null, getMessage("student_removed"));
                return;
            }
        }

        JOptionPane.showMessageDialog(null, getMessage("student_not_found"));
    }

    /**
     * Listet alle Studenten aus beiden Wohnheimen auf.
     */
    private static void listStudents() {
        StringBuilder studentList = new StringBuilder();

        if ("English".equals(language)) {

            studentList.append("Dormitory 1:\n").append(wohnheim1.listStudents()).append("\n");
            studentList.append("Dormitory 2:\n").append(wohnheim2.listStudents()).append("\n");

        } else {
            studentList.append("Studentenwohnheim1:\n").append(wohnheim1.listStudents()).append("\n");
            studentList.append("Studentenwohnheim2:\n").append(wohnheim2.listStudents()).append("\n");
        }


        JTextArea textArea = new JTextArea(studentList.toString());
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(800, 300));
        JOptionPane.showMessageDialog(null, scrollPane, getMessage("student_list_title"), JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Zeigt die Anzahl der verfügbaren Zimmer in beiden Wohnheimen an.
     */
    private static void showAvailableRooms() {
        String availableRooms1 = wohnheim1.showAvailableRooms(language);
        String availableRooms2 = wohnheim2.showAvailableRooms(language);

        String message;
        if ("English".equals(language)) {
            message = "Dormitory 1:\n" + availableRooms1 + "\n\n" + "Dormitory 2:\n" + availableRooms2;
        } else {
            message = "Studentenwohnheim1:\n" + availableRooms1 + "\n\n" + "Studentenwohnheim2:\n" + availableRooms2;
        }

        JOptionPane.showMessageDialog(null, message, getMessage("available_rooms_title"), JOptionPane.INFORMATION_MESSAGE);
    }
 
}
