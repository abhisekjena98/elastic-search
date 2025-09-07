package com.elasticsearchproject.elastic_search.EsEntity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.elasticsearch.annotations.Document;

@Getter
@Setter
@Document(indexName = "person")
public class PersonDocument {
    private String id;
    private String name;
}
