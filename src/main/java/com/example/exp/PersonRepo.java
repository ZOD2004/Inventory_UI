package com.example.exp;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@Repository
public class PersonRepo
{
    List<Person>list = new ArrayList<>(Arrays.asList(

            new Person("John Doe", "john.doe@example.com", 150L),
            new Person("Jane Smith", "jane.smith@testmail.co", 2300L),
            new Person("Michael Brown", "m.brown88@demo.io", 50L),
            new Person("Emily Davis", "edavis.pro@sample.net", 450L),
            new Person("Chris Wilson", "cwilson@mailhub.com", 999L),
            new Person("Sarah Johnson", "sjohnson@test.co", 1200L),
            new Person("David Lee", "dlee_dev@example.com", 350L),
            new Person("Anna White", "awhite.design@sample.net", 75L),
            new Person("James Taylor", "jamestaylor@demo.io", 5000L),
            new Person("Linda Martinez", "linda.m@mailhub.com", 1500L),
            new Person("Robert Anderson", "randerson@test.co", 800L),
            new Person("Jessica Thomas", "jess.thomas@example.com", 120L),
            new Person("William Jackson", "wjackson@sample.net", 2500L),
            new Person("Karen White", "karen.w@demo.io", 60L),
            new Person("Daniel Harris", "dharris@mailhub.com", 300L),
            new Person("Nancy Martin", "nmartin@test.co", 950L),
            new Person("Joseph Thompson", "jthompson@example.com", 45L),
            new Person("Lisa Garcia", "lgarcia@sample.net", 1800L),
            new Person("Charles Martinez", "cmartinez@demo.io", 3200L),
            new Person("Betty Robinson", "brobinson@mailhub.com", 100L),
            new Person("Matthew Clark", "mclark@test.co", 650L),
            new Person("Sandra Rodriguez", "srodriguez@example.com", 85L),
            new Person("Anthony Lewis", "alewis@sample.net", 4200L),
            new Person("Ashley Lee", "alee@demo.io", 150L),
            new Person("Mark Walker", "mwalker@mailhub.com", 750L),
            new Person("Kimberly Hall", "khall@test.co", 200L),
            new Person("Steven Allen", "sallen@example.com", 1100L),
            new Person("Donna Young", "dyoung@sample.net", 90L),
            new Person("Paul Hernandez", "phernandez@demo.io", 2800L),
            new Person("Michelle King", "mking@mailhub.com", 55L)

    ));
    public List<Person> findAll() {
        return list;
    }
    public void save(Person updatedPerson){

    }

}
