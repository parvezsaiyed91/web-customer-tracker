package com.luv2code.springdemo.service;

import java.util.List;

import com.luv2code.springdemo.entity.Customer;

public interface CustomerService {

	public List<Customer> getCustomer();

	public void saveCustomer(Customer thecustomer);

	public Customer getcustomer(int id);

	public void deleteCustomer(int id);
	
	public List<Customer> searchCustomers(String theSearchName);

}
