package com.practica.springboot.webapp.springboot_web.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.practica.springboot.webapp.springboot_web.models.User;

@Controller
public class UserController {

    /*
    @GetMapping("/details")
    public String getDetails(Map<String, Object> model){

        User user = new User("Edwin", "Arellano", "Tepic");
        model.put("title", "Titulo de la pagina");
        model.put("user", user);
        return "details";
    }
     */
     @GetMapping("/details")
    public String userList(Map<String, Object> model){ 

        /*User user1 = new User("Checo", "Perez", "RB");
        User user2 = new User("Charles", "Leclerc", "Ferrari");
        User user3 = new User("Valteri", "Bottas", "Cadillac");

        List<User> usersList = Arrays.asList(user1,user2,user3);
        */
        model.put("title", "Titulo del Texto");

        return "details";
    }

    // El ModelAttribute nos ayuda por si tenemos varios datos repetidos que podamos utilizar en el controlador, darle una referencia
    // Y usarlos en un futuro mandando a llamar a esa referencia en todo el controlador

    @ModelAttribute("usersList")
    public List<User> userModel(Map<String, Object> model){
        User user1 = new User("Checo", "Perez", "RB");
        User user2 = new User("Charles", "Leclerc", "Ferrari");
        User user3 = new User("Valteri", "Bottas", "");

        List<User> usersList = Arrays.asList(user1,user2,user3);
        return usersList;
    }
}
