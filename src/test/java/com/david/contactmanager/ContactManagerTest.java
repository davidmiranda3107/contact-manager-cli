package com.david.contactmanager;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ContactManagerTest {
    private ContactManager manager;

    @BeforeEach
    void setUp() {
        manager = new ContactManager();
    }

    @Test
    void addContactIncreasesSizeAndAssignsId() {
        Contact c1 = manager.addContact("Alice", "alice@example.com", "12345", List.of("friend"));
        assertNotNull(c1);
        assertEquals(1, c1.getId());
        assertEquals(1, manager.getContacts().size());

        Contact c2 = manager.addContact("Bob", "bob@example.com", "67890", List.of("work"));
        assertEquals(2, c2.getId());
        assertEquals(2, manager.getContacts().size());
    }

    @Test
    void updateContactChangesFieldsAndReturnsTrue() {
        Contact c = manager.addContact("Alice", "a@ex.com", "1111", List.of("friend"));
        boolean updated = manager.updateContact(c.getId(), "Alice Smith", "alice.smith@ex.com", "2222", List.of("friend","vip"));
        assertTrue(updated);

        Contact got = manager.getById(c.getId()).orElse(null);
        assertNotNull(got);
        assertEquals("Alice Smith", got.getName());
        assertEquals("alice.smith@ex.com", got.getEmail());
        assertEquals("2222", got.getPhone());
        assertTrue(got.getTags().contains("vip"));
    }

    @Test
    void updateNonExistentContactReturnsFalse() {
        boolean updated = manager.updateContact(999, "Name", null, null, null);
        assertFalse(updated);
    }

    @Test
    void removeContactRemovesAndReturnsTrue() {
        Contact c = manager.addContact("Charlie", "c@ex.com", "333", List.of("other"));
        assertEquals(1, manager.getContacts().size());
        boolean removed = manager.removeContact(c.getId());
        assertTrue(removed);
        assertTrue(manager.getContacts().isEmpty());
    }

    @Test
    void removeNonExistentContactReturnsFalse() {
        boolean removed = manager.removeContact(12345);
        assertFalse(removed);
    }

    @Test
    void searchFindsByNameEmailOrPhoneCaseInsensitive() {
        manager.addContact("Daniel", "dan@example.com", "555-111", List.of("a"));
        manager.addContact("Eve", "eve@ex.com", "555-222", List.of("b"));

        List<Contact> byName = manager.search("dan");
        assertEquals(1, byName.size());
        assertEquals("Daniel", byName.get(0).getName());

        List<Contact> byEmail = manager.search("EVE@EX.COM");
        assertEquals(1, byEmail.size());
        assertEquals("Eve", byEmail.get(0).getName());

        List<Contact> byPhone = manager.search("555-2");
        assertEquals(1, byPhone.size());
        assertEquals("Eve", byPhone.get(0).getName());
    }

    @Test
    void filterByTagReturnsMatchingContacts() {
        manager.addContact("Ann", "ann@ex", "1", List.of("friend"));
        manager.addContact("Ben", "ben@ex", "2", List.of("work"));
        manager.addContact("Cara", "cara@ex", "3", List.of("friend","work"));

        List<Contact> friends = manager.filterByTag("friend");
        assertEquals(2, friends.size());

        List<Contact> work = manager.filterByTag("work");
        assertEquals(2, work.size());
    }

    @Test
    void sortedByNameOrdersAlphabeticallyIgnoringCase() {
        manager.addContact("zeta", "z@ex", "1", List.of());
        manager.addContact("Alpha", "a@ex", "2", List.of());
        manager.addContact("mike", "m@ex", "3", List.of());

        List<Contact> sorted = manager.sortedByName();
        assertEquals("Alpha", sorted.get(0).getName());
        assertEquals("mike", sorted.get(1).getName());
        assertEquals("zeta", sorted.get(2).getName());
    }

    @Test
    void sortedByCreatedAtOrdersByCreationTime() throws InterruptedException {
        Contact c1 = manager.addContact("One", "o@ex", "1", List.of());
        Thread.sleep(10); // tiny gap to ensure different timestamps
        Contact c2 = manager.addContact("Two", "t@ex", "2", List.of());
        Thread.sleep(10);
        Contact c3 = manager.addContact("Three", "th@ex", "3", List.of());

        List<Contact> sorted = manager.sortedByCreatedAt();
        assertEquals(c1.getId(), sorted.get(0).getId());
        assertEquals(c2.getId(), sorted.get(1).getId());
        assertEquals(c3.getId(), sorted.get(2).getId());
    }
}
