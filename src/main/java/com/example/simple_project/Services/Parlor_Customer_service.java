package com.example.simple_project.Services;
import org.springframework.stereotype.Service;
import com.example.simple_project.Entity.Parlor_Customer;
import com.example.simple_project.Repository.Parlor_Customer_Repo;
import java.util.Optional;
@Service 
public class Parlor_Customer_service {
    Parlor_Customer_Repo ParlorCustomerRepo;
    public Parlor_Customer_service(Parlor_Customer_Repo parlorCustomerRepo){
        this.ParlorCustomerRepo=parlorCustomerRepo;
    }

    public Parlor_Customer createParlorCustomer(Parlor_Customer parlorCustomer){
        return ParlorCustomerRepo.save(parlorCustomer);
    }


 public Parlor_Customer getParlorCustomer(long id){
     Optional<Parlor_Customer> parlorCustResp= ParlorCustomerRepo.findById(id);

     if(parlorCustResp.isPresent()){
        return parlorCustResp.get();
     }
     else{
        return null;
     }


}

}
