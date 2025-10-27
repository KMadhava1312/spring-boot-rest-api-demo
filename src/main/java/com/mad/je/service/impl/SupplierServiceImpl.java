package com.mad.je.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mad.je.entity.Supplier;
import com.mad.je.repositary.SupplierRepositary;
import com.mad.je.service.SupplierService;

@Service
public class SupplierServiceImpl implements SupplierService {

	@Autowired
	private SupplierRepositary repositary;

	@Override
	public Supplier addSupplier(Supplier supplier) {
		return repositary.save(supplier);
	}

	@Override
	public List<Supplier> addSuppliers(List<Supplier> suppliers) {
		return repositary.saveAll(suppliers);
	}

	@Override
	public List<Supplier> getSuppliers() {
		return repositary.findAll();
	}

	@Override
	public Supplier getSupplierById(Integer supplierId) {
		return repositary.findById(supplierId).orElse(null);
	}

	@Override
	public Supplier getSupplierByName(String supplierName) {
		return repositary.findBySuppName(supplierName);
	}

	@Override
	public Supplier updateSupplier(Supplier supplier) {
		Supplier existingSupplier = repositary.findById(supplier.getSuppId()).orElse(null);
		if (existingSupplier != null) {
			existingSupplier.setSuppName(supplier.getSuppName());
			existingSupplier.setLocation(supplier.getLocation());
			existingSupplier.setDetails(supplier.getDetails());
		}
		return repositary.save(existingSupplier);
	}

	@Override
	public String deleteSupplier(Integer supplierId) {
		repositary.deleteById(supplierId);
		return "Supplier deleted successfully with id " + supplierId;
	}

}
