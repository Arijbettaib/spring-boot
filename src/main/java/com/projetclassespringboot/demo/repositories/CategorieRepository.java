package com.projetclassespringboot.demo.repositories;

import com.projetclassespringboot.demo.model.Categorie;
import com.projetclassespringboot.demo.model.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategorieRepository extends JpaRepository<Categorie, String> {
    Categorie findByNom(String nom);

    List<Categorie> Produits(List<Produit> produits);

}
