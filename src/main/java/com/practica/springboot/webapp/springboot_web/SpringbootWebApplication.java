package com.practica.springboot.webapp.springboot_web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

@SpringBootApplication
@PropertySource("classpath:values.properties")
public class SpringbootWebApplication {

	/*
	 * Para correr el proyecto desde la terminal y generar el jar se usa la siguiente linea de comandos
	 * 
	 * 		./mvnw clean package
	 * 
	 * El archivo jar se encontrara dentro de la carpeta target del proyecto y para ejecutarlo se usa el comando
	 * 
	 * 		java -jar ./[Nombre_del_archivo_jar].jar
	 * 
	 * OJO el nombre del archivo llevara por defecto la configuracion que tengamos en los siguientes datos del POM 
	 * 			<artifactId>springboot-web</artifactId>
	 * 			<version>0.0.1-SNAPSHOT</version>
	 */

	public static void main(String[] args) {
		SpringApplication.run(SpringbootWebApplication.class, args);
	}


}
