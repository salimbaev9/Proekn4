package models;

public class Contact {
    private String name;
    private String phonNamber;

    public Contact(String name, String phonNamber) {
        this.name = name;
        this.phonNamber = phonNamber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhonNamber() {
        return phonNamber;
    }

    public void setPhonNamber(String phonNamber) {
        this.phonNamber = phonNamber;
    }

    @Override
    public String toString() {
        return "Contact{" +
                "name='" + name + '\'' +
                ", phonNamber='" + phonNamber + '\'' +
                '}';
    }
}
