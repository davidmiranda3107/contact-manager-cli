package com.david.contactmanager;

import java.time.LocalDateTime;
import java.util.List;

public class Contact {

    private int id;
    private String name;
    private String email;
    private String phone;
    private List<String> tags; // e.g., ["work","friend"]
    private LocalDateTime createdAt;

    public Contact() { } // needed for Gson

    public Contact(int id, String name, String email, String phone, List<String> tags) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.tags = tags;
        this.createdAt = LocalDateTime.now();
    }

    // getters & setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + email + " | " + phone + " | " + tags;
    }
}
