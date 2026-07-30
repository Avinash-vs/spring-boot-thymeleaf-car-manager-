package com.jsp.Thymleaf_Example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jsp.Thymleaf_Example.entity.Car;
import com.jsp.Thymleaf_Example.service.CarService;

@Controller
public class CarController {
	
	@Autowired
	CarService cs;
	
	@GetMapping("/insert")
    public String showForm(Model model) {
        model.addAttribute("carInfo", new Car());
        return "addCar"; 
    }

    @PostMapping("/save")
    public String saveCar(@ModelAttribute("carInfo") Car c, Model model) {
        
        if (cs.isDuplicate(c)) {
            model.addAttribute("errorMessage", "Error: A " +c.getId() + " already exists!");
            return "addCar"; 
        }

        cs.save(c); 
        model.addAttribute("savedCar", c);
        model.addAttribute("carInfo", new Car()); 
        return "addCar"; 
    }
	
	@GetMapping("/Retrive") 
    public String fetchcar(Model model) { 
        
        List<Car> allCars = cs.findAllInfo(); 
        
        model.addAttribute("carList", allCars);
        
        return "fetch"; 
    }
	
//UPDATE
    @GetMapping("/edit/{id}")
    public String Modifies(@PathVariable("id") Integer id, Model model) {
        
        Car carToUpdate = cs.findById(id);
        
        if (carToUpdate == null) {
            model.addAttribute("errorMessage", "Error: Car ID " + id + " does not exist!");
            
            model.addAttribute("carInfo", new Car()); 
            return "update";
        }
        
        model.addAttribute("carInfo", carToUpdate);
        return "update";
    }
	
    // --- 2. UPDATING THE CAR ---
    @PostMapping("/processUpdate")
    public String processUpdate(@ModelAttribute("carInfo") Car car, Model model) {
        
        Car existingCar = cs.findById(car.getId());
        
        if (existingCar == null) {
            model.addAttribute("errorMessage", "Error: Car ID does not exist!");
            return "update"; 
        }
        
        cs.save(car); 
        model.addAttribute("updatedCar", car);
        
        return "update"; 
    }
    @GetMapping("/Remove")
    public String showDeleteForm() {
        return "Delete"; 
    }

    @PostMapping("/processDelete")
    public String processDelete(@RequestParam("id") Integer id, Model model) {
        
        Car existingCar = cs.findById(id);
        
        if (existingCar == null) {
            model.addAttribute("errorMessage", "Error: Car ID " + id + " does not exist in the database!");
            return "Delete"; 
        }
        
        cs.deleteById(id); 
        
        model.addAttribute("successMessage", "Successfully deleted Car ID: " + id);
        
        return "Delete"; 
    }
	
}
