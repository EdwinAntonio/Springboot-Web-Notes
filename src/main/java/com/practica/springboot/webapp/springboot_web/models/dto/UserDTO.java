package com.practica.springboot.webapp.springboot_web.models.dto;

import com.practica.springboot.webapp.springboot_web.models.User;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class UserDTO {

    private String title;
    private User user;

}
