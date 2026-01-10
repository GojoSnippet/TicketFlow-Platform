package com.ticketflow.ticketservice.cqrs.queries;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GetTicketQuery {
    
    private Long ticketId;
}
