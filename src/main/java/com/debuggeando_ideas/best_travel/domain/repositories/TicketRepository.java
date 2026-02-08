package com.debuggeando_ideas.best_travel.domain.repositories;
import com.debuggeando_ideas.best_travel.domain.Entity.TicketEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface TicketRepository extends CrudRepository<TicketEntity, UUID> {
}
