package com.universidadescuelacolombianaing.inventario_osiris.domain.repositories;

import com.universidadescuelacolombianaing.inventario_osiris.domain.entities.EstadoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

// Este es el repositorio de la entidad EstadoEntity y esta relacionado a la Entidad
public interface EstadoRepository extends JpaRepository<EstadoEntity, Integer> {
}
