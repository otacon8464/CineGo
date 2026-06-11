package com.codigo.cine.repository;

import com.codigo.cine.entity.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {

}