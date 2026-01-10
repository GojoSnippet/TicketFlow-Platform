package com.ticketflow.ticketservice.cqrs.queries;

import com.ticketflow.ticketservice.model.TicketStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GetTicketsByStatusQuery {
    
    private TicketStatus status;
}
