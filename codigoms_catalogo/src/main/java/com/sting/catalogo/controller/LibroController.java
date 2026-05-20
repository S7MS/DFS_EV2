package com.sting.catalogo.controller;

import com.sting.catalogo.dto.LibroRequestDTO;
import com.sting.catalogo.dto.LibroResponseDTO;
import com.sting.catalogo.service.LibroService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Libros", description = "Catalogo de libros. El endpoint GET /{id} es consumido por carrito, pedidos y favoritos via HTTP.")
@RestController
@RequestMapping("/api/libros")
@RequiredArgsConstructor
public class LibroController {

    private final LibroService libroService;

    @Operation(summary = "Listar todos los libros")
    @GetMapping
    public ResponseEntity<List<LibroResponseDTO>> obtenerTodos() {
        return ResponseEntity.ok(libroService.obtenerTodos());
    }

    @Operation(
        summary = "Obtener libro por ID",
        description = "Endpoint que consumen codigoms-carrito y codigoms-pedidos via FeignClient, y codigoms-favoritos via WebClient. Devuelve 404 si el libro no existe."
    )
    @GetMapping("/{id}")
    public ResponseEntity<LibroResponseDTO> obtenerPorId(
            @Parameter(description = "ID del libro", example = "1") @PathVariable Long id) {
        return libroService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Crear libro")
    @PostMapping
    public ResponseEntity<LibroResponseDTO> crear(@Valid @RequestBody LibroRequestDTO dto) {
        return ResponseEntity.status(201).body(libroService.guardar(dto));
    }

    @Operation(summary = "Eliminar libro")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (libroService.obtenerPorId(id).isEmpty()) return ResponseEntity.notFound().build();
        libroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
