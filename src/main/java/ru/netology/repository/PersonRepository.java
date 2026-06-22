package ru.netology.repository;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import ru.netology.entity.Person;

import java.util.List;


@Repository
public class PersonRepository {


    @PersistenceContext
    private EntityManager entityManager;



    public List<Person> getPersonsByCity(String city) {


        // Выборка людей по из Person городу
        return entityManager
                .createQuery(
                        "select p from Person p where lower(p.cityOfLiving)=lower(:city)",
                        Person.class
                )
                .setParameter("city", city)
                .getResultList();

    }

}