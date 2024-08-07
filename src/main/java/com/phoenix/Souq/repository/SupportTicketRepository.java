package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.SupportTicket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SupportTicketRepository extends JpaRepository<SupportTicket, Long> {

    SupportTicket save(SupportTicket supportTicket);

    Optional<SupportTicket> findById(Long id);


    SupportTicket update(SupportTicket supportTicket);
}
