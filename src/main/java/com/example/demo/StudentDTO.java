package com.example.demo;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

public record StudentDTO(
        @NotBlank @Size(max = 14)
        String studentRef,
        @NotBlank @Size(max = 60)
        String firstname,
        @NotBlank @Size(max = 60)
        String lastname,
        @NotBlank @Email @Size(max = 160)
        String email,
        @Size(max = 120)
        String company,
        @Size(max = 20)
        String phone,
        @NotBlank
        String homeAddress,
        String correspondenceAddress,
        @NotNull
        LocalDate registeredOn,
        @NotBlank
        String status,
        boolean active,
        @NotNull
        List<StudentNoteDTO> notes) {
}
