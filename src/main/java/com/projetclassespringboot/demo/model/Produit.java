package com.projetclassespringboot.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Produit {
    @Id
    private Long id;
    private String nom;
    private int quantite;
    private String photo;
    @ManyToOne
    private Categorie categorie;
}
