
package com.exemplo.salessystem.client;

import com.exemplo.salessystem.entities.Produto;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class ProdutoClient {

    private final RestClient restClient;

    public ProdutoClient(
            @Value("${api.produtos.url}") String apiUrl) {

        this.restClient = RestClient.builder()
                .baseUrl(apiUrl)
                .build();
    }

    // Lista os produtos em JSON
    public List<Produto> listarProdutosJson() {

        return restClient.get()
                .uri("/produto")
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }

    // Lista os produtos em XML
    public List<Produto> listarProdutosXml() {

        return restClient.get()
                .uri("/produto")
                .accept(MediaType.APPLICATION_XML)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }

    // Busca um produto pelo ID
    public Produto buscarPorId(long id) {

        return restClient.get()
                .uri("/produto/{id}", id)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(Produto.class);
    }

}
