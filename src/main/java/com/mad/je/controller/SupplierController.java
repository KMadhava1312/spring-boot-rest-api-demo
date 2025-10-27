package com.mad.je.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mad.je.entity.Supplier;
import com.mad.je.service.SupplierService;

@RestController
@RequestMapping("/api")
public class SupplierController {

	@Autowired
	private SupplierService service;

	@PostMapping("/addSupplier")
	public Supplier addSupplier(@RequestBody Supplier supplier) {
		return service.addSupplier(supplier);
	}

	@PostMapping("/addSuppliers")
	public List<Supplier> addSuppliers(@RequestBody List<Supplier> suppliers) {
		return service.addSuppliers(suppliers);
	}
	
	@GetMapping("/suppliers")
	public List<Supplier> getSuppliers() {
		return service.getSuppliers();
	}

	@GetMapping("/supplier-id/{id}")
	public Supplier getSupplierById(@PathVariable("id") Integer supplierId) {
		return service.getSupplierById(supplierId);
	}
	
	@GetMapping("/supplier/{name}")
	public Supplier getSupplierByName(@PathVariable("name") String supplierName) {
		return service.getSupplierByName(supplierName);
	}
	
	@PutMapping("/update")
	public Supplier updateSupplier(@RequestBody Supplier supplier) {
		return service.updateSupplier(supplier);
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteSupplier(@PathVariable("id") Integer supplierId) {
		return service.deleteSupplier(supplierId);
	}

}
