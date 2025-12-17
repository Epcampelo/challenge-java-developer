package br.com.neurotech.challenge.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ClientCreateRequest(

        @NotBlank
        String name,

        @NotNull
        @Min(0)
        Integer age,

        @NotNull
        @Min(0)
        Double income
) {
}