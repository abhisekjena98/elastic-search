package com.elasticsearchproject.elastic_search.configuration;

import org.apache.http.conn.ssl.TrustAllStrategy;
import org.apache.http.ssl.SSLContextBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.elasticsearch.client.ClientConfiguration;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchConfiguration;
import org.springframework.data.elasticsearch.repository.config.EnableElasticsearchRepositories;

import javax.net.ssl.SSLContext;

@Configuration
@EnableElasticsearchRepositories(basePackages = "com.elasticsearchproject.elastic_search")
public class ElasticSearchConfiguration extends ElasticsearchConfiguration {

  @Value("${register.elasticsearch.user}")
  private String username;

  @Value("${register.elasticsearch.password}")
  private String password;

  @Override
  public ClientConfiguration clientConfiguration() {
    return ClientConfiguration.builder().connectedToLocalhost().build();
  }

  private static SSLContext buildSSLContext() {
    try {
      return new SSLContextBuilder().loadTrustMaterial(null, TrustAllStrategy.INSTANCE).build();
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }
}
