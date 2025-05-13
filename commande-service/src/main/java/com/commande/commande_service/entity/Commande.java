package com.commande.commande_service.entity;

import jakarta.persistence.*;


import java.time.LocalDate;

@Entity
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateCommande;

    private int quantite;

    public void setId(Long id) {
    }

    // @ManyToOne
  // private User user;

    //@ManyToOne
    //private Produit produit;
}
