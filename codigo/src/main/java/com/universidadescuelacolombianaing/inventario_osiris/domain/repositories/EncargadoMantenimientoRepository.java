package com.universidadescuelacolombianaing.inventario_osiris.domain.repositories;

import com.universidadescuelacolombianaing.inventario_osiris.domain.entities.EncargadoMantenimientoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Este es el repositorio de EncargadoMantenimientoEntity
public interface EncargadoMantenimientoRepository extends JpaRepository<EncargadoMantenimientoEntity, Integer> {
	List<EncargadoMantenimientoEntity> findAllByEstado(Integer estado);
}
