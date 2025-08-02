package com.streamsexercise.controller;

import com.streamsexercise.model.Person;
import com.streamsexercise.service.FilterService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/filter")
@AllArgsConstructor
public class FilterController {

    private FilterService filterService;

    @PostMapping("/even")
    public List<String> getEvenNumbers(@RequestBody List<Integer> numbers) {
        return filterService.getEvenNumbersAsStrings(numbers);
    }

    @PostMapping("/persons")
    public List<String> filterPersons(@RequestBody List<Person> people) {
        return filterService.filterPersonNames(people);
    }
}