package com.debuggeando_ideas.best_travel.domain.repositories;

import com.debuggeando_ideas.best_travel.domain.Entity.CustomerEntity;

import org.springframework.data.repository.CrudRepository;

public interface CustomerRepository  extends CrudRepository<CustomerEntity,String> {
}
