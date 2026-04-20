package com.empleado.gestionempleado.repository;

import java.util.List;
import com.empleado.gestionempleado.model.Empleado;

public interface EmpleadoRepository {
    
    // Métodos básicos (CRUD)
    int save(Empleado empleado);
    Empleado findById(Long id);
    List<Empleado> findAll();
    int update(Empleado empleado);
    int deleteById(Long id);
    int deleteAll();
}
