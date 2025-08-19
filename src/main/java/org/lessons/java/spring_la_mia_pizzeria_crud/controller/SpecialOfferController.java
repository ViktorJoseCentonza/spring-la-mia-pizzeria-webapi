package org.lessons.java.spring_la_mia_pizzeria_crud.controller;

import org.lessons.java.spring_la_mia_pizzeria_crud.model.SpecialOffer;
import org.lessons.java.spring_la_mia_pizzeria_crud.service.SpecialOffersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/specialOffers")
public class SpecialOfferController {

    @Autowired
    private SpecialOffersService specialOffersService;

    @PostMapping("/create")
    public String store(@Valid @ModelAttribute("specialOffer") SpecialOffer specialOfferForm,
            BindingResult bindingResult, Model model) {

        if (bindingResult.hasErrors()) {
            return "specialOffers/create";
        }

        specialOffersService.create(specialOfferForm);

        return "redirect:/pizza/" + specialOfferForm.getPizza().getId();
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("specialOffer", specialOffersService.getById(id));

        return "specialOffers/edit";
    }

    @PostMapping("/edit/{id}")
    public String update(@Valid @ModelAttribute("specialOffer") SpecialOffer specialOfferForm,
            BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "specialOffers/edit";
        }
        specialOffersService.update(specialOfferForm);
        return "redirect:/pizza/" + specialOfferForm.getPizza().getId();
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        Integer pizzaId = specialOffersService.getPizzaId(id);
        specialOffersService.deleteById(id);
        return "redirect:/pizza/" + pizzaId;
    }
}
