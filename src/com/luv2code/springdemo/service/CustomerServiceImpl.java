package com.luv2code.springdemo.service;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luv2code.springdemo.dao.CustomerDAO;
import com.luv2code.springdemo.entity.Customer;

@Service
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	CustomerDAO custDAO;
	
	@Override
	@Transactional
	public List<Customer> getCustomer() {
		return custDAO.getCustomer(); 
	}

	@Override
	@Transactional
	public void saveCustomer(Customer thecustomer) {
		custDAO.saveCustomer(thecustomer);		
	}

	@Override
	@Transactional
	public Customer getcustomer(int id) {
		return custDAO.getCustomer(id);
	}

	@Override
	@Transactional
	public void deleteCustomer(int id) {
		custDAO.deleteCustomer(id);
	}
	
	@Override
    @Transactional
    public List<Customer> searchCustomers(String theSearchName) {
        return custDAO.searchCustomers(theSearchName);
    }
}
