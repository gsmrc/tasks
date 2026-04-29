package com.finMkt.es.service

import com.finMkt.es.model.Product
import co.elastic.clients.elasticsearch.ElasticsearchClient
import co.elastic.clients.elasticsearch._types.query_dsl.Query
import co.elastic.clients.elasticsearch._types.query_dsl.MatchQuery
import co.elastic.clients.elasticsearch._types.query_dsl.RangeQuery
import co.elastic.clients.elasticsearch._types.query_dsl.TermQuery
import co.elastic.clients.json.JsonData
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class ProductSearchService {

    @Autowired
    private ElasticsearchClient client

    def searchAdvanced(String keyword, Double minPrice, Double maxPrice, String category) {

        def nameQuery = MatchQuery.of(m -> m.field("name").query(keyword))._toQuery()
        def priceQuery = RangeQuery.of(r -> r.field("price")
                .gte(JsonData.of(minPrice))
                .lte(JsonData.of(maxPrice)))._toQuery()
        def categoryQuery = TermQuery.of(t -> t.field("category").value(category))._toQuery()
        return client.search(s -> s
                .index("products")
                .query(q -> q
                        .functionScore(fs -> fs
                                .query(qu -> qu
                                        .bool(b -> b
                                                .must(nameQuery)
                                                .filter(priceQuery)
                                                .filter(categoryQuery)
                                        )
                                )
                                .functions(f -> f
                                        .scriptScore(ss -> ss
                                                .script(sc -> sc
                                                        .inline(i -> i.source("doc['rating'].value * 1.2 + _score"))
                                                )
                                        )
                                )
                        )
                ),
                Product.class
        )
    }
}