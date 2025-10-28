package com.miAppJava.dao;

import org.springframework.stereotype.Service;

import com.miAppJava.models.Cliente;
import com.miAppJava.models.ObraSocial;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Service


public class Dao {

	@PersistenceContext
	private EntityManager em;
	
	
	@Transactional
	public void persistirCliente(Cliente cliente) {
		em.persist(cliente);}
	@Transactional
	public void persistirObraSocial (ObraSocial obraSocial) {
		em.persist(obraSocial);}
	
}