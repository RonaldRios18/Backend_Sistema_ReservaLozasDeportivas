package com.ProySpring.domain.repository.reserva;

import com.ProySpring.domain.model.reserva.Campo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IRepositoryCampo extends JpaRepository<Campo,Long>{
List<Campo>findBySedeId(Long id);

}
