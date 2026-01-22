package ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog;

import java.util.Objects;
import java.util.UUID;

public class AgeLimit {
    private String ageLimit;

    private UUID limitID;

    public AgeLimit(String ageLimit) {
        validate(ageLimit);
        this.limitID = UUID.randomUUID();
        this.ageLimit = ageLimit;
    }

    public AgeLimit(UUID limitID, String ageLimit) {
        validate(ageLimit);
        this.ageLimit = ageLimit;
        this.limitID = limitID;
    }

    public void setAgeLimit(String ageLimit) {
        this.ageLimit = ageLimit;
    }

    public void setLimitID(String id) {
        this.limitID = UUID.fromString(id);
    }

    public String getAgeLimit() {
        return ageLimit;
    }

    public UUID getLimitID() {
        return limitID;
    }

    private void validate(String ageLimit) {
        if (ageLimit == null || ageLimit.isEmpty()) {
            throw new IllegalArgumentException("Age limit cannot be null or empty");
        }
        if (!ageLimit.matches("^\\d{1,2}\\+$")) {  // Regex: 1-2 цифры, затем "+"
            throw new IllegalArgumentException("Wrong age limit format (expected: '18+', '0+', etc.)");
        }
        int age = Integer.parseInt(ageLimit.substring(0, ageLimit.length() - 1));
        if (age < 0 || age > 99) {
            throw new IllegalArgumentException("Age limit must be between 0+ and 99+");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        AgeLimit ageLimit1 = (AgeLimit) o;
        return Objects.equals(ageLimit, ageLimit1.ageLimit) && Objects.equals(limitID, ageLimit1.limitID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ageLimit, limitID);
    }

    @Override
    public String toString() {
        return "ru.vsu.cs.MADpixel.ELibrary.domain.entities.BookCatalog.AgeLimit{" +
                "ageLimit='" + getAgeLimit() + '\'' +
                ", limitID=" + getLimitID() +
                '}';
    }

}
