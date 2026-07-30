package com.jsp.Thymleaf_Example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.ui.Model;

import com.jsp.Thymleaf_Example.entity.Car;

public interface CarRepository extends JpaRepository<Car, Integer> {

	boolean existsByBrandAndColor(String brand, String color, int price);
	

	

}
