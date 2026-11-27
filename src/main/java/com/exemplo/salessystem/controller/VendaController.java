package com.exemplo.salessystem.controller;

import com.exemplo.salessystem.entities.Produto;
import com.exemplo.salessystem.service.VendaService;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vendas/produtos")
public class VendaController {

    private final VendaService vendaService;

    public VendaController(VendaService vendaService) {
        this.vendaService = vendaService;
    }

    // Lista produtos em JSON
    @GetMapping(
            value = "/json",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public List<Produto> listarProdutosJson() {
        return vendaService.listarProdutosJson();
    }

    // Lista produtos em XML
    @GetMapping(
            value = "/xml",
            produces = MediaType.APPLICATION_XML_VALUE
    )
    public List<Produto> listarProdutosXml() {
        return vendaService.listarProdutosXml();
    }

    // Busca produto pelo ID
    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarProduto(
            @PathVariable long id) {

        Produto produto = vendaService.buscarProduto(id);

        if (produto == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(produto);
    }

    // Lista somente produtos disponíveis
    @GetMapping("/disponiveis")
    public List<Produto> listarProdutosDisponiveis() {
        return vendaService.listarProdutosDisponiveis();
    }

}
