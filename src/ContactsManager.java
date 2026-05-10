import java.util.ArrayList;
import java.util.List;

public class ContactsManager {

    static class Contact {
        private String name;
        private String phoneNumber;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getPhoneNumber() { return phoneNumber; }
        public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    }

    // Attribut
    private List<Contact> contacts = new ArrayList<>();

    // Constructeur
    public ContactsManager() {}

    // Méthode
    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    public Contact searchContact(String name) {
        for (Contact c : contacts) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }

}