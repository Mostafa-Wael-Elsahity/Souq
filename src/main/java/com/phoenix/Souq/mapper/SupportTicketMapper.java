package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.SupportTicketDto;
import com.phoenix.Souq.entity.SupportTicket;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SupportTicketMapper {
    SupportTicketMapper INSTANCE = Mappers.getMapper(SupportTicketMapper.class);

    SupportTicketDto toDto(SupportTicket supportTicket);

    SupportTicket toEntity(SupportTicketDto supportTicketDto);

    List<SupportTicketDto> toDtoList(List<SupportTicket> supportTickets);

    List<SupportTicket> toEntityList(List<SupportTicketDto> supportTicketDtos);
}
