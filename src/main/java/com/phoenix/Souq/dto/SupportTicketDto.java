package com.phoenix.Souq.dto;

import com.phoenix.Souq.entity.StatusSupportTicket;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
@Setter
@Getter
public class SupportTicketDto {
    private String subject;
    private String description;
    private StatusSupportTicket statusSupportTicket;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime closedAt;
}
