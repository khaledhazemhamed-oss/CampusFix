package com.campusfix.repository;

import com.campusfix.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByReporterIdOrderBySubmittedAtDesc(Long reporterId);
    List<Ticket> findByReporterIdAndStatusOrderBySubmittedAtDesc(Long reporterId, String status);
    List<Ticket> findByStatusOrderBySubmittedAtDesc(String status);
    List<Ticket> findByResolverIdOrderByResolvedAtDesc(Long resolverId);
}
