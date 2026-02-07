package com.anilk.kodluyoruz.mvc;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Member {
    @NotBlank
    private String name;

    @NotBlank
    @Email
    private String email;

    private String phone;
}