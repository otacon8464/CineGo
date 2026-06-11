package com.codigo.cine.service.serviceImpl;

import com.codigo.cine.dto.request.PeliculaRequest;
import com.codigo.cine.dto.response.PeliculaResponse;
import com.codigo.cine.entity.Pelicula;
import com.codigo.cine.repository.PeliculaRepository;
import com.codigo.cine.service.PeliculaService;
import org.springframework.stereotype.Service;


@Service
public class PeliculaServiceImpl implements PeliculaService {

    private final PeliculaRepository peliculaRepository;

    public PeliculaServiceImpl(PeliculaRepository peliculaRepository) {
        this.peliculaRepository = peliculaRepository;
    }

    @Override
    public PeliculaResponse registrarPelicula(PeliculaRequest peliculaRequest){
        Pelicula pelicula = new Pelicula();
        pelicula.setTitulo(peliculaRequest.getTitulo());
        pelicula.setGenero(peliculaRequest.getGenero());
        pelicula.setDuracionMinutos(peliculaRequest.getDuracionMinutos());

        Pelicula peliculaGrabada = peliculaRepository.save(pelicula);

        PeliculaResponse response = new PeliculaResponse();
        response.setTitulo(peliculaGrabada.getTitulo());
        response.setGenero(peliculaGrabada.getGenero());
        response.setDuracionMinutos(peliculaGrabada.getDuracionMinutos());
        response.setMensaje("Pelicula grabada con exito");

        return(response);
    }
}
