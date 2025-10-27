package com.mad.je.repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mad.je.entity.Supplier;

public interface SupplierRepositary extends JpaRepository<Supplier, Integer> {
	
	public Supplier findBySuppName(String supplierName);

}
