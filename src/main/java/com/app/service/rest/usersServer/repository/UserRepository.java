package com.app.service.rest.usersServer.repository;

import com.app.service.rest.usersServer.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Старый метод оставляем для авторизации (там роли сразу не нужны)
    //Spring Data JPA умеет автоматически генерировать JPQL-запросы на основе имени метода, если оно составлено по правилам.
    User findByUsername(String username);

    // Ультра-быстрый точечный SQL-запрос для получения только username по ID (минуя загрузку всей сущности)
    @Query("SELECT u.username FROM User u WHERE u.id = :id")
    Optional<String> findUsernameById(@Param("id") Long id);

    //Ручной JPQL - LEFT JOIN FETCH: Достанет всех пользователей (даже «пустых»)(благодаря LEFT), а для тех, у кого есть роли, сразу подгрузит их в память.
    // Новый метод: загружает всех пользователей и их роли ЗА ОДИН SQL-ЗАПРОС
    @Query("SELECT DISTINCT u FROM User u LEFT JOIN FETCH u.roles")
    List<User> findAllWithRoles();

    // Новый метод: оптимизированный поиск по имени для gRPC
    @Query("SELECT u FROM User u LEFT JOIN FETCH u.roles WHERE u.username = :username")
    User findByUsernameWithRoles(@Param("username") String username);

    //Native SQL Чистый SQL под нашу базу данных на ее диалекте
    @Modifying
    @Query(value = "DELETE FROM t_user_roles WHERE user_id = :userId", nativeQuery = true)
    void deleteRolesByUserId(@Param("userId") Long userId);

    @Modifying
    @Query(value = "DELETE FROM t_user WHERE id = :userId", nativeQuery = true)
    int deleteUserByIdNative(@Param("userId") Long userId);

    // Новый метод: оптимизированный поиск по ID для gRPC
    @Query("SELECT u FROM User u LEFT JOIN FETCH u.roles WHERE u.id = :id")
    Optional<User> findByIdWithRoles(@Param("id") Long id);


}
