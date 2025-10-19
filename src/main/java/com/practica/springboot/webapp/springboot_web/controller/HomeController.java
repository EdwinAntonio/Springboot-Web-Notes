package com.practica.springboot.webapp.springboot_web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    /*
     * Controlador para redireccionar el front con redirect y forward
     * 
     * La diferencia entre Forward y Redirect es que 
     * Redirect: Refresca la pagina completa y cambia de URL
     * Forward: Se mantiene dentro de la misma peticion HTTP y no pierdes los parametros dentro del request
     */

    @GetMapping({"/","","/home"})
    public String redirectHome() {
        // return "forward:/details";
        return "redirect:/details";

    }
    
}
