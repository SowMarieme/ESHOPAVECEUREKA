package com.commande.commande_service.repository;

import com.commande.commande_service.entity.Commande;
import org.springframework.data.jpa.repository.JpaRepository;



public interface CommandeRepository extends JpaRepository<Commande, Long> {}
