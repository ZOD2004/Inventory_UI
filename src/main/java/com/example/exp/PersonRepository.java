package com.example.exp;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import com.example.exp.Person;

@Repository
public class PersonRepository{

    static List<Person>list = new ArrayList<>(Arrays.asList(
            new Person("James", "james12@example.com", 4330L, "pass7215", LocalDate.of(2023, 9, 5)),
            new Person("Mary", "mary41@example.com", 2408L, "pass5439", LocalDate.of(2023, 9, 19)),
            new Person("Robert", "robert92@example.com", 3825L, "pass2647", LocalDate.of(2023, 5, 11)),
            new Person("Patricia", "patricia69@example.com", 4831L, "pass5523", LocalDate.of(2023, 1, 29)),
            new Person("John", "john35@example.com", 3968L, "pass2567", LocalDate.of(2023, 12, 19)),
            new Person("Jennifer", "jennifer19@example.com", 2814L, "pass4552", LocalDate.of(2023, 12, 7)),
            new Person("Michael", "michael87@example.com", 3400L, "pass3369", LocalDate.of(2023, 2, 27)),
            new Person("Linda", "linda29@example.com", 879L, "pass8545", LocalDate.of(2023, 7, 23)),
            new Person("David", "david50@example.com", 1379L, "pass3459", LocalDate.of(2023, 12, 31)),
            new Person("Elizabeth", "elizabeth36@example.com", 112L, "pass5493", LocalDate.of(2023, 3, 12)),
            new Person("William", "william28@example.com", 1335L, "pass4050", LocalDate.of(2023, 8, 17)),
            new Person("Barbara", "barbara93@example.com", 3398L, "pass1665", LocalDate.of(2023, 3, 22)),
            new Person("Richard", "richard85@example.com", 2178L, "pass1842", LocalDate.of(2023, 12, 21)),
            new Person("Susan", "susan30@example.com", 3314L, "pass2079", LocalDate.of(2023, 3, 16)),
            new Person("Joseph", "joseph35@example.com", 2117L, "pass7421", LocalDate.of(2023, 1, 20)),
            new Person("Jessica", "jessica69@example.com", 3875L, "pass2400", LocalDate.of(2023, 2, 3)),
            new Person("Thomas", "thomas61@example.com", 2523L, "pass7936", LocalDate.of(2023, 7, 23)),
            new Person("Sarah", "sarah99@example.com", 1055L, "pass8598", LocalDate.of(2023, 2, 10)),
            new Person("Christopher", "christopher81@example.com", 214L, "pass9587", LocalDate.of(2023, 10, 26)),
            new Person("Karen", "karen29@example.com", 3567L, "pass5687", LocalDate.of(2023, 9, 27)),
            new Person("Charles", "charles19@example.com", 2159L, "pass7154", LocalDate.of(2023, 7, 9)),
            new Person("Lisa", "lisa35@example.com", 4064L, "pass5906", LocalDate.of(2023, 4, 30)),
            new Person("Christopher", "christopher72@example.com", 4156L, "pass3721", LocalDate.of(2023, 10, 15)),
            new Person("Nancy", "nancy13@example.com", 306L, "pass6820", LocalDate.of(2023, 2, 14)),
            new Person("Daniel", "daniel37@example.com", 4407L, "pass5448", LocalDate.of(2023, 3, 14)),
            new Person("Betty", "betty72@example.com", 3266L, "pass8726", LocalDate.of(2023, 10, 26)),
            new Person("Matthew", "matthew10@example.com", 451L, "pass6138", LocalDate.of(2023, 8, 12)),
            new Person("Margaret", "margaret89@example.com", 4033L, "pass8946", LocalDate.of(2023, 3, 9)),
            new Person("Anthony", "anthony67@example.com", 327L, "pass8888", LocalDate.of(2023, 1, 4)),
            new Person("Sandra", "sandra88@example.com", 4077L, "pass7400", LocalDate.of(2023, 12, 18)),
            new Person("Mark", "mark95@example.com", 670L, "pass9743", LocalDate.of(2023, 6, 28)),
            new Person("Ashley", "ashley81@example.com", 2366L, "pass5605", LocalDate.of(2023, 7, 1)),
            new Person("Donald", "donald16@example.com", 4602L, "pass7848", LocalDate.of(2023, 7, 14)),
            new Person("Dorothy", "dorothy62@example.com", 2566L, "pass9614", LocalDate.of(2023, 8, 13)),
            new Person("Steven", "steven35@example.com", 1822L, "pass9461", LocalDate.of(2023, 12, 13)),
            new Person("Kimberly", "kimberly48@example.com", 3652L, "pass3957", LocalDate.of(2023, 4, 7)),
            new Person("Paul", "paul29@example.com", 2326L, "pass9621", LocalDate.of(2023, 2, 8)),
            new Person("Emily", "emily88@example.com", 3441L, "pass4434", LocalDate.of(2023, 2, 27)),
            new Person("Andrew", "andrew26@example.com", 3812L, "pass7614", LocalDate.of(2023, 12, 11)),
            new Person("Donna", "donna55@example.com", 4280L, "pass4804", LocalDate.of(2023, 5, 27)),
            new Person("Joshua", "joshua88@example.com", 4313L, "pass2556", LocalDate.of(2023, 12, 5)),
            new Person("Michelle", "michelle74@example.com", 4778L, "pass2302", LocalDate.of(2023, 10, 23)),
            new Person("Kenneth", "kenneth83@example.com", 613L, "pass3073", LocalDate.of(2023, 7, 9)),
            new Person("Carol", "carol37@example.com", 4320L, "pass4723", LocalDate.of(2023, 1, 18)),
            new Person("Kevin", "kevin28@example.com", 3211L, "pass8798", LocalDate.of(2023, 12, 17)),
            new Person("Amanda", "amanda75@example.com", 1750L, "pass6236", LocalDate.of(2023, 3, 17)),
            new Person("Brian", "brian63@example.com", 989L, "pass4925", LocalDate.of(2023, 9, 21)),
            new Person("Melissa", "melissa36@example.com", 3424L, "pass1222", LocalDate.of(2023, 4, 8)),
            new Person("George", "george10@example.com", 1537L, "pass3755", LocalDate.of(2023, 8, 16)),
            new Person("Deborah", "deborah50@example.com", 1284L, "pass2911", LocalDate.of(2023, 8, 25))
    ));

    public List<Person> findAll() {
        return list;
    }
    public void save(Person updatedPerson){

    }
    public static List<Person> findByNameContaining(String name, Pageable pageable) {
        return list.stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .skip(pageable.getOffset())
                .limit(pageable.getPageSize())
                .collect(Collectors.toList());
    }

}
