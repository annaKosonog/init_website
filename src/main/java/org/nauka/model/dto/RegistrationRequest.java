package org.nauka.model.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@ToString
@Getter
public class RegistrationRequest {
    private String username;
    private String email;
    private String password;
}
