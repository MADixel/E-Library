package ru.vsu.cs.MADpixel.ELibrary.domain.value_objects;

public class Name {
    final private String name;

    public Name(String name) {
        if (name.isEmpty()) {
            throw new NullPointerException("This field can't be empty");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean isEquals(Name other_name) {
        return name.equals(other_name.getName());
    }
}
