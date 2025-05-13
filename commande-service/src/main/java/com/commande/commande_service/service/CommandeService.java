package com.commande.commande_service.service;

import com.commande.commande_service.entity.Commande;
import com.commande.commande_service.repository.CommandeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CommandeService {

    private final CommandeRepository repo;

    public CommandeService(CommandeRepository repo) {
        this.repo = repo;
    }

    public List<Commande> getAllCommandes() {
        return repo.findAll();
    }

    public Optional<Commande> getCommande(Long id) {
        return repo.findById(id);
    }

    public Commande createCommande(Commande commande) {
        return repo.save(commande);
    }

    public Commande updateCommande(Long id, Commande commande) {
        commande.setId(id);
        return repo.save(commande);
    }

    public void deleteCommande(Long id) {
        repo.deleteById(id);
    }
}