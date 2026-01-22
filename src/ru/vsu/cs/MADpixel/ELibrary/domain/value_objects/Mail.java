package ru.vsu.cs.MADpixel.ELibrary.domain.value_objects;

public class Mail {
    final private String eMail;

    public Mail(String eMail) throws Exception {
        validate(eMail);
        this.eMail = eMail;
    }

    private void validate (String eMail) throws Exception {
        if (eMail.isEmpty()) {
            throw new NullPointerException("This field can't be empty");
        }
        String [] dotSplit = eMail.split("\\.");
        if (dotSplit[dotSplit.length - 1].isEmpty() || eMail.indexOf('.') == -1) {
            throw new IllegalAccessException("Wrong email format");
        }
        int counter = 0;
        for (int i = 0; i < eMail.length(); i++) {
            if (eMail.charAt(i) == '@') {
                counter++;
            }
        }
        if (counter != 1) {
            throw new IllegalAccessException("Wrong email format");
        }
    }

    public String geteMail() {
        return eMail;
    }


    public boolean isEquals(Mail other_email) {
        return eMail.equals(other_email.geteMail());
    }
}
