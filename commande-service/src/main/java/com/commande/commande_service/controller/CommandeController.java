package com.commande.commande_service.controller;




import com.commande.commande_service.entity.Commande;
import com.commande.commande_service.service.CommandeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/commandes")
public class CommandeController {

    private final CommandeService service;

    public CommandeController(CommandeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Commande> getAll() {
        return service.getAllCommandes();
    }

    @GetMapping("/{id}")
    public Commande get(@PathVariable Long id) {
        return service.getCommande(id).orElseThrow();
    }

    @PostMapping
    public Commande create(@RequestBody Commande commande) {
        return service.createCommande(commande);
    }

    @PutMapping("/{id}")
    public Commande update(@PathVariable Long id, @RequestBody Commande commande) {
        return service.updateCommande(id, commande);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteCommande(id);
    }
}
