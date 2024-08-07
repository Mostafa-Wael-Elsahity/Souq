package com.phoenix.Souq.service;

import com.phoenix.Souq.dto.SupportTicketDto;
import com.phoenix.Souq.entity.SupportTicket;
import com.phoenix.Souq.mapper.SupportTicketMapper;
import com.phoenix.Souq.repository.SupportTicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SupportTicketService {
    private final SupportTicketRepository supportTicketRepository;

    @Autowired
    public SupportTicketService(SupportTicketRepository supportTicketRepository) {
        this.supportTicketRepository = supportTicketRepository;
    }

    public void createSupportTicket(SupportTicketDto supportTicketDto) {
        supportTicketRepository.save(SupportTicketMapper.INSTANCE.toEntity(supportTicketDto));
    }

    public void updateSupportTicket(Long id, SupportTicketDto supportTicketDto) {
        SupportTicket supportTicket = supportTicketRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("SupportTicket with id " + id + " does not exist"));
        SupportTicket updatedSupportTicket = SupportTicketMapper.INSTANCE.toEntity(supportTicketDto);
        updatedSupportTicket.setId(supportTicket.getId());
        supportTicketRepository.save(updatedSupportTicket);
    }

    public void deleteSupportTicketById(Long id) {
        SupportTicket supportTicket = supportTicketRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("SupportTicket with id " + id + " does not exist"));
        supportTicketRepository.delete(supportTicket);
    }

    public SupportTicketDto getSupportTicketById(Long id) {
        return SupportTicketMapper.INSTANCE.toDto(supportTicketRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("SupportTicket with id " + id + " does not exist")));
    }
}
