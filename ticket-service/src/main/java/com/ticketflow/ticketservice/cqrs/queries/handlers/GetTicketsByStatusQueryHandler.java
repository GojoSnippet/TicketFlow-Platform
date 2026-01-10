package com.ticketflow.ticketservice.cqrs.queries.handlers;

import com.ticketflow.ticketservice.cqrs.common.QueryResult;
import com.ticketflow.ticketservice.cqrs.queries.GetTicketsByStatusQuery;
import com.ticketflow.ticketservice.model.Ticket;
import com.ticketflow.ticketservice.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class GetTicketsByStatusQueryHandler {
    
    private final TicketRepository ticketRepository;
    
    @Transactional(readOnly = true)
    public QueryResult<List<Ticket>> handle(GetTicketsByStatusQuery query) {
        log.debug("Handling GetTicketsByStatusQuery for status: {}", query.getStatus());
        
        List<Ticket> tickets = ticketRepository.findByStatus(query.getStatus());
        return QueryResult.success(tickets);
    }
}
