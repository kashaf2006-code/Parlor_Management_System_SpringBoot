package com.example.simple_project.Repository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.simple_project.Entity.Parlor_Customer;

@Repository 
public interface Parlor_Customer_Repo extends JpaRepository<Parlor_Customer, Long> {

    //save in database

     
    }
    

