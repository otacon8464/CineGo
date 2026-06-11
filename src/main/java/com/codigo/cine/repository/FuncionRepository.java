package com.codigo.cine.repository;

import com.codigo.cine.entity.Funcion;
import com.codigo.cine.entity.TipoFuncion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FuncionRepository extends JpaRepository<Funcion, Long> {


}
