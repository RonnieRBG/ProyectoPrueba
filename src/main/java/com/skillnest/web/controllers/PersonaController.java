package com.skillnest.web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller

public class PersonaController {
	
	  @GetMapping("/")
	    public String index() {
	        return "index"; 
	    }
	 
    @PostMapping("/guardar")
    public String guardarPersona (@RequestParam String nombre,
    								@RequestParam String edad, 
    								Model model) {
    	// Procesar los datos
    	  // Validaciones
        if (nombre == null || nombre.trim().isEmpty()) {
            model.addAttribute("error", "El nombre no puede estar vacío.");
            return "index";
        }

        int edadNumero = 0;
        try {
            edadNumero = Integer.parseInt(edad);
            if (edadNumero <= 0) {
                model.addAttribute("error", "La edad debe ser mayor que cero.");
                return "index";
            }
        } catch (NumberFormatException e) {
            model.addAttribute("error", "La edad debe ser un número válido.");
            return "index";
        }
												    	
												    	 model.addAttribute("nombre", nombre); 
												    	 model.addAttribute("edad", edad);
												        return "/persona/detalles";
}
}
