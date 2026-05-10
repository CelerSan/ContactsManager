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

    private List<Contact> contacts = new ArrayList<>();

    public ContactsManager() {}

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

    // Main
    public static void main(String[] args) {

        ContactsManager myContactsManager = new ContactsManager();

        Contact contact1 = new Contact();
        contact1.setName("Alice");
        contact1.setPhoneNumber("0601010101");
        myContactsManager.addContact(contact1);

        Contact contact2 = new Contact();
        contact2.setName("Bob");
        contact2.setPhoneNumber("0602020202");
        myContactsManager.addContact(contact2);

        Contact contact3 = new Contact();
        contact3.setName("Charlie");
        contact3.setPhoneNumber("0603030303");
        myContactsManager.addContact(contact3);

        Contact contact4 = new Contact();
        contact4.setName("Diana");
        contact4.setPhoneNumber("0604040404");
        myContactsManager.addContact(contact4);

        Contact contact5 = new Contact();
        contact5.setName("Ethan");
        contact5.setPhoneNumber("0605050505");
        myContactsManager.addContact(contact5);

        Contact found = myContactsManager.searchContact("Alice");
        if (found != null) {
            System.out.println("Contact trouvé : " + found.getName() + " → " + found.getPhoneNumber());
        } else {
            System.out.println("Contact introuvable.");
        }
    }
}