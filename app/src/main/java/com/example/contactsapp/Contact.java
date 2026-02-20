package com.example.contactsapp;

public class Contact {

    private int id;
    private String fullname;
    private String phone;
    private String email;
    private String company;

    public Contact(int id, String fullname, String phone, String email, String company) {
        this.id = id;
        this.fullname = fullname;
        this.phone = phone;
        this.email = email;
        this.company = company;
    }

    public int getId() { return id; }
    public String getFullname() { return fullname; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getCompany() { return company; }
}

