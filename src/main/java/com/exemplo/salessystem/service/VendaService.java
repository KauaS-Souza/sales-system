
package com.exemplo.salessystem.service;

import com.exemplo.salessystem.client.ProdutoClient;
import com.exemplo.salessystem.entities.Produto;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VendaService {

    private final ProdutoClient produtoClient;

    public VendaService(ProdutoClient produtoClient) {
        this.produtoClient = produtoClient;
    }

    // Consulta produtos recebendo JSON
    public List<Produto> listarProdutosJson() {
        return produtoClient.listarProdutosJson();
    }

    // Consulta produtos recebendo XML
    public List<Produto> listarProdutosXml() {
        return produtoClient.listarProdutosXml();
    }

    // Busca um produto pelo ID
    public Produto buscarProduto(long id) {
        return produtoClient.buscarPorId(id);
    }

    // Retorna somente os produtos disponíveis
    public List<Produto> listarProdutosDisponiveis() {

        return produtoClient.listarProdutosJson()
                .stream()
                .filter(Produto::isDisponivel)
                .toList();
    }

}
