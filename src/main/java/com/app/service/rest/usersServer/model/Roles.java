package com.app.service.rest.usersServer.model;

import lombok.*;
import jakarta.persistence.*; // ИМПОРТ ИЗМЕНЕН

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "t_role")
public class Roles {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Делегирование базе данных.База данных сама берет встроенный счетчик, увеличивает его на 1 и присваивает новой строке
    private Long id;

    private String name;
}
