package com.devfernandes.desafiotres.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devfernandes.desafiotres.entities.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {

}
