package org.Bhanu.service;

import java.util.List;

import org.Bhanu.Exceptions.ResourceNotFoundException;
import org.Bhanu.model.customer;
import org.Bhanu.repo.customerrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class customerservice {
	
	@Autowired
	customerrepository cmrepository;
	
	public customer addcustomer(customer cm) {
		return cmrepository.save(cm);
		
	}
	 public List<customer> getAllcustomers(){
		   return cmrepository.findAll();
	 }
	 
	   public customer getcustomerById( int custId) {
		   return cmrepository.findById(custId).orElseThrow(()->new ResourceNotFoundException("Id_NotFound))" )) ;
		   }
	   
	   public customer updatecustomer(customer cm) {
	   customer cust=cmrepository.findById(cm.getCustId()).orElseThrow(()->new ResourceNotFoundException("Id_NotFound))" )) ;
	   cust.setCustName(cm.getCustName());
	   cust.setCustName(cm.getCustAdd());
	   return cmrepository.save(cust);
	   }
	   
	   public String deletecustomer(int custId) {
		   customer cust=cmrepository.findById(custId).orElseThrow(()->new ResourceNotFoundException("Id_NotFound))" )) ;;
		   cmrepository.delete(cust);
		   return  "Record sucessfully deleted";
	   }
}
