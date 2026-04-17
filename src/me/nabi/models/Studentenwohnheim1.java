package me.nabi.models;

import java.util.ArrayList;
import java.util.List;

public class Studentenwohnheim1 extends Wohnheime {
    private  final int MAX_SINGLE_ROOMS = 20;
    private  final int MAX_DOUBLE_ROOMS = 20;
    private List<Zimmer> einzelzimmer = new ArrayList<>();
    private List<Zimmer> doppelzimmer = new ArrayList<>();

    public Studentenwohnheim1() {

            for (int i = 0; i < MAX_SINGLE_ROOMS; i++) {
                einzelzimmer.add(new Zimmer(i + 1, 1));
            }
            for (int i = 0; i < MAX_DOUBLE_ROOMS; i++) {
                doppelzimmer.add(new Zimmer(i + 1, 2));
            }

    }

    public String showAvailableRooms(String language) {
        long availableSingleRooms = einzelzimmer.stream().filter(Zimmer::isAvailable).count();
        long availableDoubleRooms = doppelzimmer.stream().filter(Zimmer::isAvailable).count();
        
        if("English".equals(language)) {
            return "Single Rooms: " + availableSingleRooms + "\nDouble Rooms: " + availableDoubleRooms;
        } else {
            return "Einzelzimmer: " + availableSingleRooms + "\nDoppelzimmer: " + availableDoubleRooms;
        }
    }

    @Override
    public void addStudent(Student student, boolean saveToFile) {
        if (student.getZimmertyp()==1) {
            for (Zimmer zimmer : einzelzimmer) {
                if (zimmer.isAvailable()) {
                    zimmer.setAvailable(false);
                    break;
                }
            }
        } else if (student.getZimmertyp()==2) {
            for (Zimmer zimmer : doppelzimmer) {
                if (zimmer.isAvailable()) {
                    long occupied = students.stream().filter(s -> s.getWohnheim().equals(student.getWohnheim()) && (s.getZimmertyp()==2)).count();
                    if (occupied % 2 == 1) {
                        zimmer.setAvailable(false);
                    }
                    break;
                }
            }
        }
        super.addStudent(student, saveToFile);
    }
}
