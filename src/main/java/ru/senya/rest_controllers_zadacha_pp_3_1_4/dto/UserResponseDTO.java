package ru.senya.rest_controllers_zadacha_pp_3_1_4.dto;



import java.util.List;

public class UserResponseDTO {
    private Long id;
    private String name;
    private String surname;
    private int age;
    private String email;
    private List<String> roles;


    public UserResponseDTO() {}

    public UserResponseDTO(Long id,String name, String surname, int age, String email, List<String> roles) {
        this.id = id;
        this.name = name;
        this.surname =surname;
        this.age = age;
        this.email = email;
        this.roles = roles;
    }

    public UserResponseDTO(Long id, String name, String surname, int age, String email) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
}