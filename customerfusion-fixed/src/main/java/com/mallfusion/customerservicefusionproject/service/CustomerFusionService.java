package com.mallfusion.customerservicefusionproject.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mallfusion.customerservicefusionproject.entity.CustomerFusion;
import com.mallfusion.customerservicefusionproject.repository.CustomerFusionRepository;

@Service
public class CustomerFusionService {

    @Autowired
    private CustomerFusionRepository repository;

    public CustomerFusion saveCustomer(CustomerFusion customer) {
        return repository.save(customer);
    }

    public List<CustomerFusion> getAllCustomers() {
        return repository.findAll();
    }

    public CustomerFusion getCustomerById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteCustomer(Long id) {
        repository.deleteById(id);
    }
}