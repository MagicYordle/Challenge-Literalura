package com.Yordle.libreria.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Respuesta(
        List<DatosLibro> results
) {}
