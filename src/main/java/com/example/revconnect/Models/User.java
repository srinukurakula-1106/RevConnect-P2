package com.example.revconnect.Models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "users")
public class User {

    // ================= ID =================
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ================= LOGIN =================
    private String username;
    private String email;
    private String password;

    // ================= ACCOUNT TYPE =================
    @Enumerated(EnumType.STRING)
    private AccountType accountType;

    // ================= BASIC PROFILE =================
    private String name;
    private String bio;
    private String profilePicPath;
    private String location;
    private String website;

    // ================= LINKS =================
    @ElementCollection
    private List<String> socialLinks;

    @ElementCollection
    private List<String> externalLinks;

    @ElementCollection
    private List<String> productsOrServices;

    // ================= CONSTRUCTORS =================
    public User() {
        // required by JPA
    }

    // PERSONAL USER
    public User(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.accountType = AccountType.PERSONAL;
    }

    // CREATOR / BUSINESS
    public User(String username, String email, String password, AccountType accountType) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.accountType = accountType;
    }

    // ================= GETTERS & SETTERS =================

    public Long getId() {
        return id;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
