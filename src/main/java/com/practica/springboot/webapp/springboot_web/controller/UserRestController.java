package com.practica.springboot.webapp.springboot_web.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practica.springboot.webapp.springboot_web.models.User;
import com.practica.springboot.webapp.springboot_web.models.dto.UserDTO;



@RestController
@RequestMapping("/api")  //Es el encabezado que va por defecto en toda estructura API
public class UserRestController {

    @GetMapping("/detailsRest2") //Podemos utilizar @RequestMapping(path="",RequestMethod.[TIPO]) y es lo mismo, 
                                //ya que funciona como un GetMapping
    public UserDTO details(){
        User user = new User("Edwin", "Antonio", "Mexico");
        UserDTO userDTO = new UserDTO("Hola mundo", user);
        
        return userDTO;
    }

    /*      Como trabajar una peticion de una lista de un objeto  */

    @GetMapping("/list")
    public List<User> userList(){ 

        User user1 = new User("Checo", "Perez", "RB");
        User user2 = new User("Charles", "Leclerc", "Ferrari");
        User user3 = new User("Valteri", "Bottas", "Cadillac");

        List<User> usersList = Arrays.asList(user1,user2,user3);
        /*
        List<User> userList = new ArrayList<>();
        userList.add(user1);
        userList.add(user2);
        userList.add(user3);
        */
        return usersList;
    }

    /*          Este Mapping como el de detailsRest2 funcionan exactamente igual 

    @GetMapping("/detailsRest") //Podemos utilizar @RequestMapping(path="",RequestMethod.[TIPO]) y es lo mismo, 
                                //ya que funciona como un GetMapping
    public Map<String, Object> details(){
        User user = new User("Edwin", "Antonio", "Mexico");
        Map<String, Object> data = new HashMap<String, Object>();
        
        data.put("name", user.getName());
        data.put("lastName", user.getLastName());
        data.put("address",user.getAddress());
        data.put("datos", user);

        return data;
    }*/


}
