import java.util.ArrayList;
import java.util.Scanner;

public class ContactManager {

    static ArrayList<Contact> contacts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n**** Contact Management System ****");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Update Contact");
            System.out.println("5. Delete Contact");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 : addContact();
                break;
                case 2 :viewContacts();
                break;
                case 3 : searchContact();
                break;
                case 4 : updateContact();
                break;
                case 5 : deleteContact();
                case 0 : {
                    System.out.println("Thank you!");
                    return;
                }
                default : System.out.println("Invalid choice!");
            }
        }
    }

    // CREATE
    static void addContact() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        if (!phone.matches("\\d+")) {
            System.out.println("Phone must contain digits only!");
            return;
        }

        for (Contact c : contacts) {
            if (c.getPhone().equals(phone)) {
                System.out.println("Contact with this phone already exists!");
                return;
            }
        }

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            System.out.println("Invalid email format!");
            return;
        }

        contacts.add(new Contact(name, phone, email));
        System.out.println("Contact added successfully!");
    }

    // READ
    static void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found!");
            return;
        }

        for (Contact c : contacts) {
            System.out.println(c.getName() + " | " + c.getPhone() + " | " + c.getEmail());
        }
    }

    // SEARCH
    static void searchContact() {
        System.out.print("Enter name to search: ");
        String key = sc.nextLine().toLowerCase();

        for (Contact c : contacts) {
            if (c.getName().toLowerCase().contains(key)) {
                System.out.println(c.getName() + " | " + c.getPhone() + " | " + c.getEmail());
                return;
            }
        }
        System.out.println("Contact not found!");
    }

    // UPDATE
    static void updateContact() {
        System.out.print("Enter phone number to update: ");
        String phone = sc.nextLine();

        for (Contact c : contacts) {
            if (c.getPhone().equals(phone)) {
                System.out.print("Enter new name: ");
                c.setName(sc.nextLine());

                System.out.print("Enter new email: ");
                c.setEmail(sc.nextLine());

                System.out.println("Contact updated!");
                return;
            }
        }
        System.out.println("Contact not found!");
    }

    // DELETE
    static void deleteContact() {
        System.out.print("Enter phone number to delete: ");
        String phone = sc.nextLine();

        for (Contact c : contacts) {
            if (c.getPhone().equals(phone)) {
                contacts.remove(c);
                System.out.println("Contact deleted!");
                return;
            }
        }
        System.out.println("Contact not found!");
    }
}

