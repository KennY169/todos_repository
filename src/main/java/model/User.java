package model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;


@Entity
@Table (name = "Users")
public class User {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name")
    @NotNull(message = "У пользователя должно быть имя")
    @Size(min = 3, max = 30, message = "Имя пользователя должно быть от 3 до 30 символов")
    private String name;

    @Column(name = "email")
    @NotNull(message = "У пользователя должен быть email")
    @Email
    private String email;
    @Column(name = "email")
    @NotNull
    private String password;

    @Column(name = "created_at")
    private Long created_at;

    @OneToMany
    private List <Task> tasks;

}
