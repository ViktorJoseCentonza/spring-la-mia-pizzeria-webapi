package org.lessons.java.spring_la_mia_pizzeria_crud.service;

import java.util.List;
import java.util.Optional;

import org.lessons.java.spring_la_mia_pizzeria_crud.model.Pizza;
import org.lessons.java.spring_la_mia_pizzeria_crud.model.SpecialOffer;
import org.lessons.java.spring_la_mia_pizzeria_crud.repository.PizzaRepository;
import org.lessons.java.spring_la_mia_pizzeria_crud.repository.SpecialOffersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PizzaService {
    @Autowired
    private PizzaRepository PizzaRepository;

    @Autowired
    private SpecialOffersRepository specialOffersRepository;

    public List<Pizza> findAll() {
        return PizzaRepository.findAll();
    }

    public Optional<Pizza> findById(Integer id) {
        return PizzaRepository.findById(id);
    }

    public Pizza getById(Integer id) {
        return PizzaRepository.findById(id).get();
    }

    public List<Pizza> findByName(String query) {
        return PizzaRepository.findByNameContainingIgnoreCase(query);
    }

    public Pizza create(Pizza pizza) {
        return PizzaRepository.save(pizza);
    }

    public Pizza update(Pizza pizza) {
        return PizzaRepository.save(pizza);
    }

    public void delete(Pizza pizza) {

        for (SpecialOffer specialOfferToDelete : pizza.getSpecialOffers()) {
            specialOffersRepository.delete(specialOfferToDelete);
        }

        PizzaRepository.delete(pizza);
    }

    public void deleteById(Integer id) {

        Pizza pizza = getById(id);

        for (SpecialOffer specialOfferToDelete : pizza.getSpecialOffers()) {
            specialOffersRepository.delete(specialOfferToDelete);
        }

        PizzaRepository.delete(pizza);
    }

}
