package com.codigo.cine.dto.response;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PeliculaResponse {

    private String titulo;
    private String genero;
    private Integer duracionMinutos;
    private String mensaje;
}
