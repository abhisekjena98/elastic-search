package com.elasticsearchproject.elastic_search.rest;

import com.elasticsearchproject.elastic_search.rest.dto.PersonDto;
import com.elasticsearchproject.elastic_search.service.PersonService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/person")
public class PersonController {

  private final PersonService personService;

  @PostMapping("/save")
  public void savePerson(@RequestBody PersonDto request) {
    personService.savePerson(request);
  }
}
