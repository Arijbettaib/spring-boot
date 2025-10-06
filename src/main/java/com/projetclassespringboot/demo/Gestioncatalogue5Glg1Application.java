package com.projetclassespringboot.demo;

import com.projetclassespringboot.demo.model.Categorie;
import com.projetclassespringboot.demo.model.Produit;
import com.projetclassespringboot.demo.repositories.CategorieRepository;
import com.projetclassespringboot.demo.repositories.ProduitRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.UUID;

@SpringBootApplication
public class Gestioncatalogue5Glg1Application {

	public static void main(String[] args) {
		SpringApplication.run(Gestioncatalogue5Glg1Application.class, args);
	}

	@Bean
	CommandLineRunner runner(ProduitRepository produitRepository,
							 CategorieRepository categorieRepository) {

		return args -> {
			categorieRepository.save(new Categorie(UUID.randomUUID().toString(), "informatique"));

			categorieRepository.save(Categorie.builder()
					.nom("electronique")
					.id(UUID.randomUUID().toString())
					.build());

			produitRepository.save(Produit.builder()
					.nom("pc portable")
					.quantite(50)
					.categorie(categorieRepository.findByNom("informatique"))
					.build());
		};
	}
}
