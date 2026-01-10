package com.ticketflow.ticketservice.cqrs.queries.handlers;

import com.ticketflow.ticketservice.cqrs.common.QueryResult;
import com.ticketflow.ticketservice.cqrs.queries.GetTicketsByUserQuery;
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
public class GetTicketsByUserQueryHandler {
    
    private final TicketRepository ticketRepository;
    
    @Transactional(readOnly = true)
    public QueryResult<List<Ticket>> handle(GetTicketsByUserQuery query) {
        log.debug("Handling GetTicketsByUserQuery for user ID: {}", query.getUserId());
        
        List<Ticket> tickets = ticketRepository.findByUserId(query.getUserId());
        return QueryResult.success(tickets);
    }
}
