package com.example.simple_project.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.simple_project.Entity.Parlor_Customer;
import com.example.simple_project.Services.Parlor_Customer_service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RequestMapping("/parlor-customers")
@RestController
public class Parlor_Customer_Controller {
     Parlor_Customer_service parlorCustomerService;

     //Injecting the dependies of servce class into controller class
     public Parlor_Customer_Controller(Parlor_Customer_service parlorCustomerService) {
        this.parlorCustomerService = parlorCustomerService; }



//create parlor customer
@PostMapping
public ResponseEntity<Parlor_Customer> createParlorCustomer(@RequestBody Parlor_Customer parlorCustomer) {
    Parlor_Customer createdParlorCustomer = parlorCustomerService.createParlorCustomer(parlorCustomer);
    return ResponseEntity.status(HttpStatus.CREATED).body(createdParlorCustomer);
}

//read parlor customer
@GetMapping("/{id}")
public ResponseEntity<Parlor_Customer> getParlorCustomer(@PathVariable long id) {
  Parlor_Customer getParlorCustomerResp=parlorCustomerService.getParlorCustomer(id);
if (getParlorCustomerResp==null) {
  return ResponseEntity.notFound().build();
}

return ResponseEntity.ok(getParlorCustomerResp);

}
//update parlor customer    

//delete parlor customer



}
