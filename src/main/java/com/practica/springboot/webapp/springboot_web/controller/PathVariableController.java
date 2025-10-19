package com.practica.springboot.webapp.springboot_web.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practica.springboot.webapp.springboot_web.models.User;
import com.practica.springboot.webapp.springboot_web.models.dto.ParamDTO;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/var")
public class PathVariableController {

    /* 
     * La notacion @Value es utilizada cuando queramos hacer referencia a un dato especifico de nuestro archivo application.properties 
     * Y queramos usarlo en nuestras clases, de esta manera no comprometemos datos sencibles al momento de subir cambios en
     * nuestras aplicaciones 
     * 
     * OJO, Podemos crear diferentes archivos properties dentro de nuestra carpeta resources y con que variable no se llamen igual, 
     * no importa en que archivo properties se encuentre el dato, en caso de crear nuevos properties hay que agregarlos en 
     * nuestra clase Application.java (La clase principal con la que se ejecuta la API)
     * con la notacion @PropertySource("classpath:[Nombre_Archivo].properties") ó
     * @PropertySources({
     *  @PropertySource("classpath:[Nombre_Archivo].properties"),
     *  ...
     * })
    */

    @Value("${config.codigo}")
    private int codigo;
    @Value("${config.listOfValue}")
    private List<String> valueList;

    /* 
     * Con la notacion Value tambien podemos modificar/inyectar valores a nuestros datos en properties con el signo #{} el cual
     * es una SPEL (Expresion de Lenguage Spring) y nos ayuda a usar modificaciones
     */

    @Value("#{'${config.corredores}'.toUpperCase().split(',')}")
    private List<String> corredores;

    @Value("#{'${config.corredores}'.toUpperCase()}")
    private String corredores2;

    /*
     * Cuando vayamos a usar algun objeto de tipo JSON en nuestros properties hay que hacer referencia a nuestro dato sin las comillas
     * simples ''
     */

    @Value("#{${config.valueMap}}")
    private Map<String, Object> valueMap;

    @Value("#{${config.valueMap}.product}")
    private String valueMapProduct;

    @Value("#{${config.valueMap}.price}")
    private List<String> valueMapPrice;


    /* La notacion PathVariable tambien tiene el siguiente esquema como si fuera un @RequestParam */

    @GetMapping("/baz/{message}")
    public ParamDTO baz(@PathVariable(required = false, name = "nota") String message) {
        ParamDTO param = new ParamDTO();
        param.setMessage(message);
        param.setCode(0);
        return param;
    }

    @GetMapping("/mix/{product}/{id}")
    public Map<String, Object> mixPathVariable(@PathVariable String product, @PathVariable Long id) {
        Map<String, Object> mapa = new HashMap<>();
        mapa.put("product", product);
        mapa.put("id", id);
        return mapa;
    }
    
    @PostMapping("/create")
    public User create(@RequestBody User user){
        return user;
    }

    /* La notacion @Value tambien puede pasar como parametro en vez de usar variables */

    @GetMapping("/values")
    public Map<String, Object> values(@Value("${config.mensaje}") String mensaje) {
        Map<String, Object> json = new HashMap<>();

        json.put("mensaje", mensaje);
        json.put("codigo", codigo);
        json.put("listOfValue", valueList);
        json.put("corredores", corredores);
        json.put("corredoresString", corredores2);
        json.put("valueMap", valueMap);
        json.put("valueMapProduct", valueMapProduct);
        json.put("valueMapPrice", valueMapPrice);

        return json;
    }
    
    
}
