package com.ticketflow.ticketservice.cqrs.commands;

import com.ticketflow.ticketservice.model.TicketStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UpdateTicketStatusCommand {
    
    private Long ticketId;
    private TicketStatus status;
}
