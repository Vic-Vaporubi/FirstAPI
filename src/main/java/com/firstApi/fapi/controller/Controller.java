package com.firstApi.fapi.controller;

import com.firstApi.fapi.database.model.ProdutosEntity;
import com.firstApi.fapi.dto.ProdutoDto;
import com.firstApi.fapi.service.Service;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/hello")
@RequiredArgsConstructor
public class Controller {

    private final Service produtoService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProdutosEntity> findProdutos(){
        return produtoService.findProdutos();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutosEntity createProduto(@RequestBody ProdutoDto produtoDto){
        return produtoService.createProduto(produtoDto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutosEntity updateProduto(@PathVariable Integer id,
                                        @RequestBody ProdutoDto produtoDto){
        return produtoService.updateProduto(produtoDto, id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduto(@PathVariable Integer id){
        produtoService.deleteProduto(id);
    }
}
