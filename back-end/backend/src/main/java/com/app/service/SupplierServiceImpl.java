package com.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dao.IAdminDao;
import com.app.dao.IIngredientDao;
import com.app.dao.ISupplierDao;
import com.app.dto.SupplierDTO;
import com.app.pojos.SupplierIngredient;

@Service
public class SupplierServiceImpl implements ISupplierService {

	@Autowired
	private ISupplierDao supplierRepo;

	@Autowired
	private IAdminDao adminRepo;

	@Autowired
	private IIngredientDao ingredientRepo;

	public String addSupplierIngredient(SupplierDTO supplier) {

		try {
			System.out.println(adminRepo.getSupplier(supplier.getSupplierId()));
			supplierRepo.save(new SupplierIngredient(adminRepo.getSupplier(supplier.getSupplierId()).get(),
					ingredientRepo.findById(supplier.getIngredientId()).get(), supplier.getPrice()));
			return "Ingredient added successfully";
		} catch (Exception e) {
            e.printStackTrace();
			return "ingredient addition failed";
		}

	}
}
