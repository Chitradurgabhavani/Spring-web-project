package com.codinghub.springwebapplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codinghub.springwebapplication.entity.Productentity;
import com.codinghub.springwebapplication.service.Productservice;

@RestController
@RequestMapping("/products")
public class Productcontroller 
{
  @Autowired
  private Productservice serv;
  @PostMapping("/insert")
  public Productentity save(@RequestBody Productentity product) {
	  return serv.save(product);
  }
  @PostMapping("/insertall")
  public List<Productentity> saveAll(@RequestBody List<Productentity> products) {
      return serv.saveAll(products);
  }
  @GetMapping("/{id}")
  public Productentity getById(@PathVariable int id)
  {
	  return serv.getById(id);
  }
  @GetMapping("/getall")
  public List<Productentity> getAll()
  {
	  return serv.getAll();
  }
  
  @PutMapping("/update")
  public Productentity update(@RequestBody Productentity products)
  {
	  return serv.update(products);
  }
  @DeleteMapping("/{id}")
  public ResponseEntity<String> deleteById(@PathVariable int id) {
      serv.deleteById(id);
      return ResponseEntity.ok("Product deleted successfully");
  }
}
