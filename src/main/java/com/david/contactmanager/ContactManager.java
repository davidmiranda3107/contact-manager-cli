package com.david.contactmanager;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ContactManager {
    private List<Contact> contacts = new ArrayList<>();
    private int nextId = 1;

    public ContactManager() { }

    public List<Contact> getContacts() { return contacts; }

    public void setContacts(List<Contact> contacts) {
        this.contacts = contacts != null ? contacts : new ArrayList<>();
        this.nextId = contacts.stream().mapToInt(Contact::getId).max().orElse(0) + 1;
    }

    public Contact addContact(String name, String email, String phone, List<String> tags) {
        Contact c = new Contact(nextId++, name, email, phone, tags);
        contacts.add(c);
        return c;
    }

    public boolean updateContact(int id, String name, String email, String phone, List<String> tags) {
        Optional<Contact> opt = contacts.stream().filter(c -> c.getId() == id).findFirst();
        if (opt.isEmpty()) return false;
        Contact c = opt.get();
        if (name != null) c.setName(name);
        if (email != null) c.setEmail(email);
        if (phone != null) c.setPhone(phone);
        if (tags != null) c.setTags(tags);
        return true;
    }

    public boolean removeContact(int id) {
        return contacts.removeIf(c -> c.getId() == id);
    }

    public Optional<Contact> getById(int id) {
        return contacts.stream().filter(c -> c.getId() == id).findFirst();
    }

    // Search by name/email/phone containing the query (case-insensitive)
    public List<Contact> search(String query) {
        String q = query.toLowerCase();
        return contacts.stream()
                .filter(c -> (c.getName()!=null && c.getName().toLowerCase().contains(q)) ||
                        (c.getEmail()!=null && c.getEmail().toLowerCase().contains(q)) ||
                        (c.getPhone()!=null && c.getPhone().toLowerCase().contains(q)))
                .collect(Collectors.toList());
    }

    // Filter by tag
    public List<Contact> filterByTag(String tag) {
        String t = tag.toLowerCase();
        return contacts.stream()
                .filter(c -> c.getTags() != null && c.getTags().stream().anyMatch(s -> s.toLowerCase().equals(t)))
                .collect(Collectors.toList());
    }

    // Sort by name or creation date
    public List<Contact> sortedByName() {
        return contacts.stream()
                .sorted(Comparator.comparing(Contact::getName, Comparator.nullsLast(String::compareToIgnoreCase)))
                .collect(Collectors.toList());
    }

    public List<Contact> sortedByCreatedAt() {
        return contacts.stream()
                .sorted(Comparator.comparing(Contact::getCreatedAt, Comparator.nullsLast(Comparator.naturalOrder())))
                .collect(Collectors.toList());
    }
}
