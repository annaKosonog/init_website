package org.nauka.model.dao;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long userId;

    @NotBlank(message = "Username is required")
    private String username;

    @Email(message = "Invalid email address format")
    @NotBlank(message = "Email cannot be empty ")
    private String email;

    @Size(min = 3, max = 20, message = "The password must be between 3 and 20 characters long.")
    private String password;
}
