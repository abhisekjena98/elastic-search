package com.elasticsearchproject.elastic_search.service;

import com.elasticsearchproject.elastic_search.EsEntity.PersonDocument;
import com.elasticsearchproject.elastic_search.EsRepository.PersonRepository;
import com.elasticsearchproject.elastic_search.rest.dto.PersonDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PersonService {

  private final PersonRepository personRepository;

  public void savePerson(PersonDto dto) {
    PersonDocument document = mapToPersonDocument(dto);
    personRepository.save(document);
  }

  private PersonDocument mapToPersonDocument(PersonDto dto) {
    PersonDocument document = new PersonDocument();
    document.setId(dto.getId());
    document.setName(dto.getName());
    return document;
  }
}
