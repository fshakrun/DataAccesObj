package ru.netology;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import ru.netology.entity.Person;
import ru.netology.repository.PersonRepository;


import java.util.List;


import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
class PersonRepositoryTest {


    @Autowired
    private PersonRepository repository;



    @Test
    void shouldReturnPersonsByCity() {


        List<Person> persons =
                repository.getPersonsByCity("Moscow");


        assertFalse(persons.isEmpty());


        Person person = persons.get(0);


        assertEquals(
                "Moscow",
                person.getCityOfLiving()
        );

    }

}