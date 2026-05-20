package com.sting.catalogo.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition(
    info = @Info(
        title = "codigoms-catalogo",
        version = "1.0",
        description = "Proveedor central de libros y categorias. " +
                      "Los microservicios carrito, pedidos y favoritos consultan este servicio via HTTP " +
                      "cuando necesitan validar o enriquecer datos de un libro. " +
                      "Puerto: 8082"
    )
)
@Configuration
public class OpenApiConfig {}
