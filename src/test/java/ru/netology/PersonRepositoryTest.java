package ru.netology;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import ru.netology.entity.Person;
import ru.netology.repository.PersonRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
class PersonRepositoryTest {


    @Autowired
    private PersonRepository repository;


    @Test
    void shouldReturnPersonsByCity() {

        List<Person> persons =
                repository.findAllByCityOfLiving("Moscow");


        assertFalse(persons.isEmpty());


        assertTrue(
                persons.stream()
                        .allMatch(person ->
                                person.getCityOfLiving()
                                        .equals("Moscow"))
        );
    }


    @Test
    void shouldReturnPersonsYoungerThanAge() {

        List<Person> persons =
                repository.findAllByAgeLessThanOrderByAgeAsc(35);


        assertFalse(persons.isEmpty());


        assertTrue(
                persons.get(0).getAge()
                        <= persons.get(1).getAge()
        );

    }


    @Test
    void shouldFindPersonByNameAndSurname() {


        Optional<Person> person =
                repository.findByNameAndSurname(
                        "Alexey",
                        "Ivanov"
                );


        assertTrue(person.isPresent());


        assertEquals(
                "Moscow",
                person.get().getCityOfLiving()
        );

    }

}