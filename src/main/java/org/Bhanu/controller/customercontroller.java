package org.Bhanu.controller;

import java.util.List;

import org.Bhanu.model.customer;
import org.Bhanu.service.customerservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customer")
public class customercontroller {
	
	@Autowired
	customerservice cmservice;
	
   @PostMapping("/add")
	public customer addcustomer(@RequestBody customer cm) {
	return cmservice.addcustomer(cm);
}
   @GetMapping("/fetch")
   public List<customer> getAllcustomers(){
	   return cmservice.getAllcustomers();
	   
   }
   
   @GetMapping("/fetch/{custId}")
   public customer getcustomerById(@PathVariable int custId) {
	   return cmservice.getcustomerById(custId);
   }
   @PutMapping("/update")
   public customer updatecustomer(@RequestBody customer cm1) {
	  return cmservice.updatecustomer(cm1) ;
   }
   @DeleteMapping("/delete/{custId}")
   public String deletecustomer(@PathVariable int custId) {
	   return cmservice.deletecustomer(custId);
   }
}
