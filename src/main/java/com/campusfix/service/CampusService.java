package com.campusfix.service;

import com.campusfix.model.Account;
import com.campusfix.model.Ticket;
import com.campusfix.repository.AccountRepository;
import com.campusfix.repository.TicketRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CampusService {
    private final AccountRepository accounts;
    private final TicketRepository tickets;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public CampusService(AccountRepository accounts, TicketRepository tickets) {
        this.accounts = accounts;
        this.tickets = tickets;
    }

    public boolean validUsername(String username) {
        return username.matches("[a-zA-Z0-9_]{3,24}");
    }

    public boolean validPassword(String password) {
        return password.matches("[!-~]{8,40}");
    }

    public String register(String name, String username, String password) {
        if (name.isBlank() || name.length() < 2 || name.length() > 50)
            return "Name must be 2 to 50 characters.";
        if (!validUsername(username))
            return "Username must be 3 to 24 letters, numbers or underscores.";
        if (!validPassword(password))
            return "Password must be 8 to 40 printable characters, without spaces.";
        if (accounts.findByUsername(username) != null)
            return "Username is already taken.";

        accounts.save(new Account(name, username, encoder.encode(password), "STUDENT"));
        return null;
    }

    public Account login(String username, String password) {
        if (!validUsername(username) || !validPassword(password))
            return null;
        Account account = accounts.findByUsername(username);
        if (account != null && encoder.matches(password, account.getPassword()))
            return account;
        return null;
    }

    public void createStaff(String password) {
        if (accounts.findByUsername("staff") == null) {
            if (!validPassword(password))
                throw new IllegalArgumentException("Invalid staff password configuration");
            accounts.save(new Account("Maintenance Team", "staff",
                    encoder.encode(password), "STAFF"));
        }
    }

    public Account getAccount(Long id) {
        return accounts.findById(id).orElseThrow();
    }

    public String submit(Long userId, String title, String location, String description) {
        if (title.isBlank() || title.length() > 60)
            return "Enter a title (1 to 60 characters).";
        if (location.isBlank() || location.length() > 60)
            return "Enter a location (1 to 60 characters).";
        if (description.isBlank() || description.length() > 250)
            return "Enter a description (1 to 250 characters).";
        tickets.save(new Ticket(title, location, description, getAccount(userId)));
        return null;
    }

    public List<Ticket> studentOpen(Long id) {
        return tickets.findByReporterIdAndStatusOrderBySubmittedAtDesc(id, "OPEN");
    }

    public List<Ticket> studentHistory(Long id) {
        return tickets.findByReporterIdOrderBySubmittedAtDesc(id);
    }

    public List<Ticket> openTickets() {
        return tickets.findByStatusOrderBySubmittedAtDesc("OPEN");
    }

    @Transactional
    public boolean resolve(Long id, Long staffId) {
        Ticket ticket = tickets.findById(id).orElse(null);
        if (ticket == null || !ticket.getStatus().equals("OPEN"))
            return false;
        ticket.resolve(getAccount(staffId));
        tickets.save(ticket);
        return true;
    }

    public List<Ticket> staffHistory(Long id) {
        return tickets.findByResolverIdOrderByResolvedAtDesc(id);
    }
}
