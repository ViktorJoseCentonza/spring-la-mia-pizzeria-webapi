package org.lessons.java.spring_la_mia_pizzeria_crud.service;

import java.util.List;
import java.util.Optional;

import org.lessons.java.spring_la_mia_pizzeria_crud.model.SpecialOffer;
import org.lessons.java.spring_la_mia_pizzeria_crud.repository.SpecialOffersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SpecialOffersService {

    @Autowired
    private SpecialOffersRepository specialOffersRepository;

    public List<SpecialOffer> findAll() {
        return specialOffersRepository.findAll();
    }

    public SpecialOffer getById(Integer id) {
        Optional<SpecialOffer> specialOfferAttempt = specialOffersRepository.findById(id);
        if (specialOfferAttempt.isEmpty()) {

        }
        return specialOfferAttempt.get();
    }

    public SpecialOffer create(SpecialOffer specialOffer) {
        return specialOffersRepository.save(specialOffer);
    }

    public SpecialOffer update(SpecialOffer specialOffer) {
        return specialOffersRepository.save(specialOffer);
    }

    public void delete(SpecialOffer specialOffer) {
        specialOffersRepository.delete(specialOffer);
    }

    public void deleteById(Integer id) {
        specialOffersRepository.deleteById(id);
    }

    public Integer getPizzaId(Integer id) {
        return getById(id).getPizza().getId();
    }
}
