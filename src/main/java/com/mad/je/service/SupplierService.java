package com.mad.je.service;

import java.util.List;

import com.mad.je.entity.Supplier;


public interface SupplierService {

	public Supplier addSupplier(Supplier supplier);

	public List<Supplier> addSuppliers(List<Supplier> suppliers);

	public List<Supplier> getSuppliers();

	public Supplier getSupplierById(Integer supplierId);

	public Supplier getSupplierByName(String supplierName);

	public Supplier updateSupplier(Supplier supplier);

	public String deleteSupplier(Integer supplierId);

}
