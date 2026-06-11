package com.codigo.cine.service;

import com.codigo.cine.controller.PeliculaController;
import com.codigo.cine.dto.request.PeliculaRequest;
import com.codigo.cine.dto.response.PeliculaResponse;
import com.codigo.cine.entity.Pelicula;

public interface PeliculaService {

    PeliculaResponse registrarPelicula(PeliculaRequest peliculaRequest);

}
