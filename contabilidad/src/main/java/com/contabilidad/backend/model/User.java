package com.contabilidad.backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "users")
public class User {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long Id;

    @Column(name = "email",length = 255)
    private String email;

    @Column(name = "password",length = 255)
    private String pasword;

    @Column(name = "name",length = 255)
    private String name;
    @Column(name = "created_at")
    private LocalDateTime dateTime;
}
