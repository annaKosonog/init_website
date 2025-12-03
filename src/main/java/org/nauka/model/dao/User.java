package org.nauka.model.dao;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
@EqualsAndHashCode
@ToString
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long userId;

    @NotBlank(message = "Username is required")
    private String username;

    @Email(message = "Invalid email address format")
    @NotBlank(message = "Email cannot be empty ")
    private String email;

    @NotBlank(message = "The password must be between 3 and 20 characters long.")
    private String password;
}
