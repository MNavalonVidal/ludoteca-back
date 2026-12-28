package com.ccsw.tutorial.customer;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.ccsw.tutorial.customer.model.Customer;

public interface CustomerRepository extends CrudRepository<Customer, Long> {

    /**
     * Busca un cliente por su nombre ignorando mayúsculas y minúsculas.
     *
     * @param name nombre del cliente
     * @return {@link Optional} con el {@link Customer} si existe, o vacío en caso contrario
     */
    Optional<Customer> findByNameIgnoreCase(String name);
}
