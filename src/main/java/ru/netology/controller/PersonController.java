package ru.netology.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.entity.Person;
import ru.netology.repository.PersonRepository;

import java.util.List;


@RestController
@RequestMapping("/persons")
public class PersonController {


    private final PersonRepository repository;


    public PersonController(PersonRepository repository) {
        this.repository = repository;
    }


    @GetMapping("/by-city")
    public List<Person> getByCity(
            @RequestParam String city
    ) {

        return repository.getPersonsByCity(city);

    }

}