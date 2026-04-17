package me.nabi.models;

import me.nabi.Main;
import java.util.Objects;

public class Student {
    private String name;
    private int matrikelnummer;
    private Integer zimmertyp;
    private String wohnheim;

    public Student(String name, int matrikelnummer, String wohnheim, Integer zimmertyp) {
        this.name = name;
        this.matrikelnummer = matrikelnummer;
        this.wohnheim = wohnheim;
        this.zimmertyp = zimmertyp;
    }

    public String getName() {
        return name;
    }

    public int getMatrikelnummer() {
        return matrikelnummer;
    }

    public String getWohnheim() {
        return wohnheim;
    }

    public Integer getZimmertyp() {
        return zimmertyp;
    }

    @Override
    public String toString() {
        return name + " - "+ Main.getMessage("matriculation_number") + " " + matrikelnummer + ", "+ Main.getMessage("dormitory") +": " + wohnheim + ", "+ Main.getMessage("room_type") +": " + Main.RoomIdToStr(zimmertyp);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return matrikelnummer == student.matrikelnummer && Objects.equals(name, student.name) && Objects.equals(wohnheim, student.wohnheim) && Objects.equals(zimmertyp, student.zimmertyp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, matrikelnummer, wohnheim, zimmertyp);
    }
}
