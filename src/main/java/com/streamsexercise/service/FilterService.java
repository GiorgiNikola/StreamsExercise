package com.streamsexercise.service;

import com.streamsexercise.model.Person;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FilterService {

    public List<String> getEvenNumbersAsStrings(List<Integer> numbers) {
        return numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(String::valueOf)
                .collect(Collectors.toList());
    }

    public List<String> filterPersonNames(List<Person> people) {
        return people.stream()
                .filter(p -> p.getAge() > 20)
                .map(Person::getName)
                .filter(name -> !name.toLowerCase().startsWith("a"))
                .collect(Collectors.toList());
    }
}
