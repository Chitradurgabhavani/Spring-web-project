package com.codinghub.springwebapplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.codinghub.springwebapplication.entity.Productentity;
import com.codinghub.springwebapplication.repository.Productrepo;
@Service
public class Productservice {

	@Autowired
	private Productrepo repo;
	
	public Productentity save(Productentity product)
	{
		return repo.save(product);
	}

	public List<Productentity> saveAll(List<Productentity> products) {
		// TODO Auto-generated method stub
		return repo.saveAll(products);
	}

	public Productentity getById(int id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}
	public List<Productentity> getAll()
	{
		return repo.findAll();
	}

	public Productentity update(Productentity products) {
		// TODO Auto-generated method stub
		return repo.save(products);
	}
	 public void deleteById(int id)
	 {
	        repo.deleteById(id);
	 }
}
