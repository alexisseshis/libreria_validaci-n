package com.puce.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 100, message = "El título no puede superar 100 caracteres")
    @Column(unique = true)
    private String titulo;

    @NotBlank(message = "La editorial es obligatoria")
    private String editorial;

    @NotBlank(message = "El género es obligatorio")
    private String genero;

    @NotNull(message = "El número de páginas es obligatorio")
    @Min(value = 1, message = "Debe tener al menos 1 página")
    private Integer numero_paginas;

    // Tres datos adicionales del libro
    @NotBlank(message = "El autor es obligatorio")
    private String autor;

    @NotNull(message = "El año de publicación es obligatorio")
    @Min(value = 1000, message = "Ingrese un año válido")
    @Max(value = 2100, message = "Ingrese un año válido")
    private Integer anioPublicacion;

    @NotBlank(message = "El ISBN es obligatorio")
    private String isbn;
}
