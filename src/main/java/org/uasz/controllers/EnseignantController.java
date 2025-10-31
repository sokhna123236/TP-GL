package org.uasz.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.uasz.entities.Enseignant;
import org.uasz.repositories.EnseignantRepository;

import java.util.List;

@Controller
@RequestMapping("/enseignant")
public class EnseignantController {

    @Autowired
    private EnseignantRepository enseignantRepository;

    // Afficher la liste des enseignants
    @GetMapping("/index")
    public String index(Model model) {
        List<Enseignant> enseignants = enseignantRepository.findAll();
        model.addAttribute("enseignants", enseignants);
        return "enseignant_list"; // correspond à enseignant_list.html
    }

    // Formulaire pour ajouter un nouvel enseignant
    @GetMapping("/ajout")
    public String ajouter(Model model) {
        model.addAttribute("enseignant", new Enseignant());
        return "enseignant_ajouter"; // correspond à enseignant_ajouter.html
    }

    // Sauvegarder un nouvel enseignant ou mise à jour
    @PostMapping("/save")
    public String save(@ModelAttribute("enseignant") Enseignant enseignant) {
        enseignantRepository.save(enseignant);       // enregistre en base
        return "redirect:/enseignant/index";         // redirige vers la liste
    }


    // Formulaire pour modifier un enseignant
    @GetMapping("/modifier/{id}")
    public String modifier(@PathVariable("id") Long id, Model model) {
        Enseignant enseignant = enseignantRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Id invalide :" + id));
        model.addAttribute("enseignant", enseignant);
        return "enseignant_modifier"; // correspond à enseignant_modifier.html
    }

    // Supprimer un enseignant
    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable("id") Long id) {
        Enseignant enseignant = enseignantRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Id invalide :" + id));
        enseignantRepository.delete(enseignant);
        return "redirect:/enseignant/index";
    }
}
