package org.lessons.java.springlamiapizzeriacrud.controller;

import org.lessons.java.springlamiapizzeriacrud.model.Pizza;
import org.lessons.java.springlamiapizzeriacrud.repository.PizzaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/pizza")
public class PizzaController {

    @Autowired
    private PizzaRepository pizzaRepository;

    @GetMapping
    public String index(Model model){

        List<Pizza> pizzas = pizzaRepository.findAll();

        model.addAttribute("pizze", pizzas);
        return "pizzas/index";
    }

    @GetMapping("/{id}")
    public String pizzaShow(@PathVariable("id") Integer id, Model model){
        Pizza pizza =  pizzaRepository.findById(id).get();
        model.addAttribute("pizza", pizza);
        return "pizzas/pizzaDetail";
    }

    @GetMapping("/search")
    public String searchBar(@RequestParam(name = "search") String search, Model model){
        List<Pizza> pizza = pizzaRepository.findByNameContaining(search);
        model.addAttribute("pizze", pizza);
        return "pizzas/index";
    }
}
