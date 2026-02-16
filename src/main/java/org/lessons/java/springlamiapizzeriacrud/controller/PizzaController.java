package org.lessons.java.springlamiapizzeriacrud.controller;

import jakarta.validation.Valid;
import org.lessons.java.springlamiapizzeriacrud.model.Pizza;
import org.lessons.java.springlamiapizzeriacrud.repository.PizzaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/pizza")
public class PizzaController {

    @Autowired
    private PizzaRepository pizzaRepository;

    @GetMapping
    public String index(Model model) {

        List<Pizza> pizzas = pizzaRepository.findAll();

        model.addAttribute("pizze", pizzas);
        return "pizzas/index";
    }

    @GetMapping("/{id}")
    public String pizzaShow(@PathVariable("id") Integer id, Model model) {
        Pizza pizza = pizzaRepository.findById(id).get();
        model.addAttribute("pizza", pizza);
        return "pizzas/pizzaDetail";
    }

    @GetMapping("/search")
    public String searchBar(@RequestParam(name = "search") String search, Model model) {
        List<Pizza> pizza = pizzaRepository.findByNameContaining(search);
        model.addAttribute("pizze", pizza);
        return "pizzas/index";
    }

    @GetMapping("/create")
    public String createPizza(Model model) {
        model.addAttribute("pizza", new Pizza());
        return "pizzas/newPizza";
    }

    @PostMapping("/create")
    public String storePizza(@Valid @ModelAttribute("pizza") Pizza pizzaForm, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "pizzas/newPizza";
        }
        pizzaRepository.save(pizzaForm);
        return "redirect:/pizza";
    }

    @GetMapping("/edit/{id}")
    public String editPizza(@PathVariable Integer id, Model model) {
        model.addAttribute("pizza", pizzaRepository.findById(id).get());
        return "pizzas/editPizza";
    }

    @PostMapping("/edit/{id}")
    public String updatePizza(@Valid @ModelAttribute("pizza") Pizza pizzaForm, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "pizzas/editPizza";
        }
        pizzaRepository.save(pizzaForm);
        return "redirect:/pizza";
    }

    @PostMapping("/delete/{id}")
    public String deletePizza(@PathVariable Integer id) {
        pizzaRepository.deleteById(id);
        return "redirect:/pizza";
    }
}
