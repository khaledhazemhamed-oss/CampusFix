package com.campusfix.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tickets")
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 60)
    @NotBlank
    @Size(max = 60)
    private String title;

    @Column(nullable = false, length = 60)
    @NotBlank
    @Size(max = 60)
    private String location;

    @Column(nullable = false, length = 250)
    @NotBlank
    @Size(max = 250)
    private String description;

    @Column(nullable = false, length = 10)
    @NotBlank
    @Pattern(regexp = "OPEN|RESOLVED")
    private String status = "OPEN";

    @Column(nullable = false)
    @NotNull
    private LocalDateTime submittedAt = LocalDateTime.now();
    private LocalDateTime resolvedAt;

    @ManyToOne(optional = false)
    @JoinColumn(name = "reporter_id")
    @NotNull
    private Account reporter;

    @ManyToOne
    @JoinColumn(name = "resolver_id")
    private Account resolver;

    public Ticket() {}

    public Ticket(String title, String location, String description, Account reporter) {
        this.title = title;
        this.location = location;
        this.description = description;
        this.reporter = reporter;
    }

    public void resolve(Account staff) {
        status = "RESOLVED";
        resolver = staff;
        resolvedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getLocation() { return location; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public LocalDateTime getSubmittedAt() { return submittedAt; }
    public LocalDateTime getResolvedAt() { return resolvedAt; }
    public Account getReporter() { return reporter; }
    public Account getResolver() { return resolver; }
}
