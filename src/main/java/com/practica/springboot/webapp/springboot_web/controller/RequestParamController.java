package com.practica.springboot.webapp.springboot_web.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.practica.springboot.webapp.springboot_web.models.dto.ParamDTO;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/params")
public class RequestParamController {

    /*  Gracias al RequestParam nosotros podemos obtener o enviar datos que provengan del PATH URL para usarlo en nuestra API 
     *  Una cosa en caso de que queramos obtener como referencia otro tipo de nombre se podría hacer con 
     *  @RequestParam(required = false, name = "carta") de esta manera podemos llamar al atributo de una manera, pero recibir otro
     *  nombre como paramentro en este caso CARTA en nuestro PATH URL
    */

    @GetMapping("/foo")
    public ParamDTO paramDto(@RequestParam(required = false) String message){
        ParamDTO param = new ParamDTO();
        param.setMessage(message.isEmpty() ? "No hay mensaje" : message);
        return param;
    }

    /*   Con este ejemplo podemos obtener diferentes datos de diferentes tipos de datos para usarlo en nuestros controladores  
     *   Para separar dentor de una URL usamos el '&' para agregar valor de otro dato 'text?=....&code?=....'
    */

    @GetMapping("/bar")
    public ParamDTO bar(@RequestParam(required = false) String text, @RequestParam(required = false) Integer code){
        ParamDTO params = new ParamDTO();
        params.setMessage(text != null ? text : "No hay texto");
        params.setCode(code != null ? code : 0);
        return params;
    }
    
    /*
        Hay una forma nativa de hacerlo sin notaciones y es con el HttpServletRequest, es exactamente lo mismo
        pero a la antigua
    
    @GetMapping("/bar")
    public ParamDTO bar(HttpServletRequest request){
        ParamDTO params = new ParamDTO();
        params.setMessage(request.getParameter("text"));
        params.setCode(Integer.parseInt(request.getParameter("code")));
        return params;
    }*/

}
