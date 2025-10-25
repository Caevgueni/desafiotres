package com.devfernandes.desafiotres.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.devfernandes.desafiotres.entities.Client;
import com.devfernandes.desafiotres.repositories.ClientRepository;
import com.devfernandes.desafiotres.services.exceptions.DatabaseException;
import com.devfernandes.desafiotres.services.exceptions.ResourceNotFoundException;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ClientService {

	@Autowired
	private ClientRepository repository;

	@Transactional(readOnly = true)
	public Page<Client> findAll(Pageable pageable) {

		Page<Client> list = repository.findAll(pageable);
		return list;

	}

	@Transactional(readOnly = true)
	public Client findById(Long id) {

		Optional<Client> result = repository.findById(id);
		Client clent = repository.findById(id).orElseThrow(
				 () -> new ResourceNotFoundException("Recurso não encontrado") );
		
		return clent;
	}

	@Transactional
	public Client insert(Client cliente){	
		return  repository.save(cliente);
		
	}

	@Transactional
	public Client update(Long id, Client obj) {
		
		try {
		Client entity= repository.getReferenceById(id);
		updateData(entity, obj);
		return repository.save(entity);
		}
		catch(EntityNotFoundException e) {
			throw new ResourceNotFoundException("Recurso nao Encontrado");
		}
	}

	private void updateData(Client entity, Client obj) {

		entity.setName(obj.getName());
		entity.setCpf(obj.getCpf());
		entity.setIncome(obj.getIncome());
		entity.setBirthDate(obj.getBirthDate());
        entity.setChildren(obj.getChildren());
		
	}
	
	@Transactional(propagation = Propagation.SUPPORTS)
	public void delete(Long id) {
		if(!repository.existsById(id)) {
			
		throw new ResourceNotFoundException("Recurso nao encontrado");
	}
	try {
		repository.deleteById(id);
	}
	catch(DataIntegrityViolationException e) {
		throw new DatabaseException("falha de integridade referencial");
	}
	}

}