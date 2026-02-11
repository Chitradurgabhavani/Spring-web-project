package com.codinghub.springwebapplication.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codinghub.springwebapplication.entity.Productentity;

@Repository
public interface Productrepo extends JpaRepository <Productentity,Integer>
{



}
