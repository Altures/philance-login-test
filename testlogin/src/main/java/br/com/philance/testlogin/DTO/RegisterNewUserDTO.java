package br.com.philance.testlogin.DTO;

public record RegisterNewUserDTO(
        String username,
        String password,
        String email,
        String document,
        char type
) {
}
