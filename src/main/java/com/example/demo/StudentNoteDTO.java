package com.example.demo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record StudentNoteDTO(
        @NotBlank
        String kind,
        @NotBlank @Size(max = 1000)
        String text,
        LocalDate recordedAt
) {
}
