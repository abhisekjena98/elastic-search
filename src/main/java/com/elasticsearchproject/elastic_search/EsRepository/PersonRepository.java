package com.elasticsearchproject.elastic_search.EsRepository;

import com.elasticsearchproject.elastic_search.EsEntity.PersonDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface PersonRepository extends ElasticsearchRepository<PersonDocument,String> {

}
