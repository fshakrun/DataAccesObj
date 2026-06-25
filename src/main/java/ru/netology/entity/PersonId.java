package ru.netology.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "PERSONS")
@IdClass(PersonId.class)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PersonId {


    @Id
    private String name;


    @Id
    private String surname;


    @Id
    private Integer age;


    @Column(name = "phone_number")
    private String phoneNumber;


    @Column(name = "city_of_living")
    private String cityOfLiving;

}