package com.ra2.Act1.controller;

import com.ra2.Act1.model.Customer; 
import com.ra2.Act1.repository.CustomerRepository;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;


@RestController
@RequestMapping("/api")

public class CustomerController {
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@RequestMapping("/hello")
	public String jdbctemp() {
		
		return "hello";
		}
	@PostMapping("/init-db")
	public String initializeDatabase() {
		customerRepository.createTableCustomers();
		customerRepository.insertSampleData();
		return "Base de datdes inicialitzada correctament";
	}
	@PostMapping("/customer")
	public ResponseEntity<String> createCustomers(@RequestBody Customer customer) {
	    for (int i = 1; i <= 10; i++) {
	        Customer c = new Customer();
	        c.setFirstName(customer.getFirstName() + i);
	        c.setLastName(customer.getLastName() + i);
	        c.setAge(customer.getAge() + i);
	        c.setCicle(customer.getCicle());
	        c.setYear(customer.getYear());
	        c.setDataCreated(java.time.LocalDateTime.now());
	        c.setDataUpdated(java.time.LocalDateTime.now());
	        
	        // Guarda cada customer a la base de dades
	        customerRepository.save(c);
	    }

	    return ResponseEntity
	            .status(HttpStatus.CREATED)
	            .body("S'han inserit correctament 10 alumnes!");
	}
	@GetMapping("/customer")
	public ResponseEntity<?> getAllCustomers() {
		 try {
		        List<Customer> customers = customerRepository.findAll();

		        if (customers == null || customers.isEmpty()) {
		            // Si no hi ha cap registre, retornem status 200 amb body null
		            return ResponseEntity.ok(null);
		        }

		        // Retornem la llista completa amb status 200 OK
		        return ResponseEntity.ok(customers);

		    } catch (Exception e) {	
		        // Si hi ha algun error inesperat, retornem 500 però sense trencar l'app
		        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
		                .body("Error al recuperar els usuaris: " + e.getMessage());
		    
		}
	}
	@GetMapping("/customer/{customer_id}")
	public ResponseEntity<?> getCustomerById(@PathVariable("customer_id") long id) {
	    try {
	        Customer customer = customerRepository.findById(id);

	        if (customer == null) {	
	            // Si no troba cap usuari amb aquell ID
	        	return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Customer no trobat");
	        }

	        // Si existeix, el retornem amb status 200 OK
	        return ResponseEntity.ok(customer);

	    } catch (Exception e) {
	        // Captura errors (com SQL o id invàlid)
	        return ResponseEntity.status(org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR)
	                .body("Error al recuperar el customer amb id " + id + ": " + e.getMessage());
	    }
	}
	@PutMapping("/customer/{customer_id}")
	public ResponseEntity<?> updateCustomer(
	        @PathVariable("customer_id") long id,
	        @RequestBody Customer updatedCustomer) {
	    try {
	        // Comprovem si existeix el customer
	        Customer existing = customerRepository.findById(id);
	        if (existing == null) {
	            return ResponseEntity.ok(null);
	        }

	        // Actualitzem tots els camps
	        existing.setFirstName(updatedCustomer.getFirstName());
	        existing.setLastName(updatedCustomer.getLastName());
	        existing.setAge(updatedCustomer.getAge());
	        existing.setCicle(updatedCustomer.getCicle());
	        existing.setYear(updatedCustomer.getYear());
	        existing.setDataUpdated(java.time.LocalDateTime.now());

	        // Guardem canvis a la BBDD
	        customerRepository.update(existing);

	        // Retornem el customer actualitzat
	        return ResponseEntity.ok(existing);

	    } catch (Exception e) {
	        return ResponseEntity.status(org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR)
	                .body("Error al actualitzar el customer amb id " + id + ": " + e.getMessage());
	    }
	}
	@PatchMapping("/customer/{customer_id}/age")
	public ResponseEntity<Customer> updateCustomerAge(
	        @PathVariable("customer_id") long customerId,
	        @RequestParam("age") int age) {

	    Customer existing = customerRepository.findById(customerId);

	    if (existing == null) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
	    }

	    // Actualitzar només l'age i dataUpdated
	    existing.setAge(age);
	    existing.setDataUpdated(java.time.LocalDateTime.now());
	    customerRepository.update(existing);

	    return ResponseEntity.ok(existing);
	}
	@DeleteMapping("/customer/{customer_id}")
	public ResponseEntity<String> deleteCustomer(@PathVariable("customer_id") long customerId) {
	    boolean deleted = customerRepository.deleteById(customerId);

	    if (deleted) {
	        return ResponseEntity.ok("Customer amb id " + customerId + " eliminat correctament.");
	    } else {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                             .body("No s'ha trobat cap customer amb id " + customerId);
	    }
	}
}
