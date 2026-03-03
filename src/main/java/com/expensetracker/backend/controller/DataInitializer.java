package com.expensetracker.backend.controller;

import com.expensetracker.backend.entity.Category;
import com.expensetracker.backend.repository.CategoryRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    @Autowired
    private CategoryRepository categoryRepository;

    @PostConstruct
    public void init() {
        if (categoryRepository.count() == 0) {

            Category food = new Category();
            food.setName("Food");

            Category travel = new Category();
            travel.setName("Travel");

            Category bills = new Category();
            bills.setName("Bills");

            Category entertainment = new Category();
            entertainment.setName("Entertainment");

            categoryRepository.save(food);
            categoryRepository.save(travel);
            categoryRepository.save(bills);
        }
    }
}
