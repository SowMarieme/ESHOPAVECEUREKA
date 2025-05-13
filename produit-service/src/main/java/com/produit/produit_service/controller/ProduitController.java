package com.produit.produit_service.controller;

import com.produit.produit_service.entity.Produit;
import com.produit.produit_service.service.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/produits")
public class ProduitController {

    @Autowired
    private ProduitService produitService;

    @GetMapping
    public CollectionModel<EntityModel<Produit>> getAllProduits() {
        List<EntityModel<Produit>> produits = produitService.getAllProduits().stream()
                .map(p -> EntityModel.of(p,
                        linkTo(methodOn(ProduitController.class).getProduit(p.getId())).withSelfRel()))
                .collect(Collectors.toList());

        return CollectionModel.of(produits,
                linkTo(methodOn(ProduitController.class).getAllProduits()).withSelfRel());
    }

    @GetMapping("/{id}")
    public EntityModel<Produit> getProduit(@PathVariable Long id) {
        Produit produit = produitService.getProduitById(id).orElseThrow();
        return EntityModel.of(produit,
                linkTo(methodOn(ProduitController.class).getProduit(id)).withSelfRel(),
                linkTo(methodOn(ProduitController.class).getAllProduits()).withRel("produits"));
    }

    @PostMapping
    public Produit createProduit(@RequestBody Produit produit) {
        return produitService.createProduit(produit);
    }

    @PutMapping("/{id}")
    public Produit updateProduit(@PathVariable Long id, @RequestBody Produit produit) {
        return produitService.updateProduit(id, produit);
    }

    @DeleteMapping("/{id}")
    public void deleteProduit(@PathVariable Long id) {
        produitService.deleteProduit(id);
    }
}
