package com.david.contactmanager;


import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ContactManager manager = new ContactManager();
        FileHandler fh = new FileHandler();

        List<Contact> loaded = fh.load();
        if (loaded != null) manager.setContacts(loaded);

        while (true) {
            System.out.println("\n=== Contact Manager ===");
            System.out.println("1. Add contact");
            System.out.println("2. List contacts");
            System.out.println("3. View contact by ID");
            System.out.println("4. Update contact");
            System.out.println("5. Delete contact");
            System.out.println("6. Search");
            System.out.println("7. Filter by tag");
            System.out.println("8. Save");
            System.out.println("9. Exit");
            System.out.print("Choose: ");

            String opt = scanner.nextLine().trim();
            switch (opt) {
                case "1":
                    System.out.print("Name: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Email: ");
                    String email = scanner.nextLine().trim();
                    System.out.print("Phone: ");
                    String phone = scanner.nextLine().trim();
                    System.out.print("Tags (comma separated): ");
                    String tagsLine = scanner.nextLine().trim();
                    List<String> tags = tagsLine.isEmpty() ? null :
                            Arrays.stream(tagsLine.split(",")).map(String::trim).toList();
                    Contact created = manager.addContact(name, email, phone, tags);
                    System.out.println("Created: " + created);
                    break;

                case "2":
                    manager.getContacts().forEach(System.out::println);
                    break;

                case "3":
                    System.out.print("Enter ID: ");
                    int id = Integer.parseInt(scanner.nextLine().trim());
                    manager.getById(id).ifPresentOrElse(
                            c -> System.out.println(c),
                            () -> System.out.println("Contact not found.")
                    );
                    break;

                case "4":
                    System.out.print("Enter ID to update: ");
                    int uid = Integer.parseInt(scanner.nextLine().trim());
                    System.out.print("New name (enter to skip): ");
                    String nn = scanner.nextLine();
                    System.out.print("New email (enter to skip): ");
                    String ne = scanner.nextLine();
                    System.out.print("New phone (enter to skip): ");
                    String np = scanner.nextLine();
                    System.out.print("New tags (comma separated, enter to skip): ");
                    String nts = scanner.nextLine();
                    List<String> ntags = nts.isEmpty() ? null : Arrays.stream(nts.split(",")).map(String::trim).toList();
                    boolean updated = manager.updateContact(uid, nn.isEmpty()?null:nn, ne.isEmpty()?null:ne, np.isEmpty()?null:np, ntags);
                    System.out.println(updated ? "Updated." : "Contact not found.");
                    break;

                case "5":
                    System.out.print("Enter ID to delete: ");
                    int did = Integer.parseInt(scanner.nextLine().trim());
                    boolean removed = manager.removeContact(did);
                    System.out.println(removed ? "Deleted." : "Contact not found.");
                    break;

                case "6":
                    System.out.print("Search query (name/email/phone): ");
                    String q = scanner.nextLine().trim();
                    manager.search(q).forEach(System.out::println);
                    break;

                case "7":
                    System.out.print("Tag to filter by: ");
                    String tag = scanner.nextLine().trim();
                    manager.filterByTag(tag).forEach(System.out::println);
                    break;

                case "8":
                    fh.save(manager.getContacts());
                    break;

                case "9":
                    fh.save(manager.getContacts());
                    System.out.println("Bye.");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}