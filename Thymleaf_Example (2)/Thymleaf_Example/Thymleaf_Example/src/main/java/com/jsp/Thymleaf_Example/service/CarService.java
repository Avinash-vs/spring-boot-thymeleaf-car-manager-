package com.jsp.Thymleaf_Example.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import com.jsp.Thymleaf_Example.entity.Car;
import com.jsp.Thymleaf_Example.repository.CarRepository;

@Service
public class CarService {
	
	@Autowired
	CarRepository cr;

	public boolean isDuplicate(Car c) {
        return cr.existsByBrandAndColor(c.getBrand(), c.getColor(), 0);
    }
    public void save(Car c) {
        cr.save(c);
    }
	
	public List<Car> findAllInfo(){
		return cr.findAll();
	}
	
	public Car findById(Integer id) {
        return cr.findById(id).orElse(null); 
    }
	
	public void deleteById(Integer id) {
        cr.deleteById(id);
    }
	


	
}
