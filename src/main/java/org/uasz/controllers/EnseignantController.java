package org.uasz.controllers;

import ch.qos.logback.core.model.Model;
import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.uasz.entities.Enseignant;
@Controller
@RequestMapping("/enseignant")
public class EnseignantController {

    @RequestMapping("/index")
    public String index(Model model) {

        return "enseignant_list"; // correspond à enseignant_list.html
    }
    @RequestMapping("/ajout")
    public String ajouter() {

        return "enseignant_ajouter";

    }
    public String save() {
        return "enseignant_save";
    }


}
