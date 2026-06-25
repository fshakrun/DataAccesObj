package ru.netology.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.entity.Person;
import ru.netology.repository.PersonRepository;

import java.util.List;
import java.util.Optional;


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

        return repository.findAllByCityOfLiving(city);

    }



    @GetMapping("/by-age")
    public List<Person> getByAge(
            @RequestParam Integer age
    ) {

        return repository.findAllByAgeLessThanOrderByAgeAsc(age);

    }



    @GetMapping("/by-name")
    public Optional<Person> getByName(
            @RequestParam String name,
            @RequestParam String surname
    ) {

        return repository.findByNameAndSurname(name, surname);

    }

}