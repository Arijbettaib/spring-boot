package com.projetclassespringboot.demo.controller;

import com.projetclassespringboot.demo.model.Produit;
import com.projetclassespringboot.demo.repositories.ProduitRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    private final ProduitRepository produitRepository;

    public ProduitController(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }

    @GetMapping
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    @PostMapping
    public Produit addProduit(@RequestBody Produit produit) {
        return produitRepository.save(produit);
    }

    @DeleteMapping
    public void deleteAllProduits() {
        produitRepository.deleteAll();
    }
}
