package com.campusfix.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "accounts")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    @NotBlank
    @Size(min = 2, max = 50)
    private String fullName;

    @Column(unique = true, nullable = false, length = 24)
    @NotBlank
    @Pattern(regexp = "[a-zA-Z0-9_]{3,24}")
    private String username;

    @Column(nullable = false, length = 100)
    @NotBlank
    @Size(max = 100)
    private String password;

    @Column(nullable = false, length = 10)
    @NotBlank
    @Pattern(regexp = "STUDENT|STAFF")
    private String role;

    public Account() {}

    public Account(String fullName, String username, String password, String role) {
        this.fullName = fullName;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
}
