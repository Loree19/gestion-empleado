package com.empleado.gestionempleado.controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.empleado.gestionempleado.model.Empleado;
import com.empleado.gestionempleado.repository.EmpleadoRepository;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {
    
    @Autowired
    private EmpleadoRepository empleadoRepository;
    
    // Crear nuevo empleado
    @PostMapping
    public ResponseEntity<String> createEmpleado(@RequestBody Empleado empleado) {
        try {
            empleadoRepository.save(empleado);
            return new ResponseEntity<>("Empleado creado exitosamente", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al crear: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // Obtener todos
    @GetMapping
    public ResponseEntity<List<Empleado>> getAllEmpleados() {
        try {
            List<Empleado> empleados = new ArrayList<>();
            empleadoRepository.findAll().forEach(empleados::add);
            return new ResponseEntity<>(empleados, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Empleado> getEmpleadoById(@PathVariable("id") Long id) {
        Empleado empleado = empleadoRepository.findById(id);
        if (empleado != null) {
            return new ResponseEntity<>(empleado, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<String> updateEmpleado(@PathVariable("id") Long id, @RequestBody Empleado empleadoDetails) {
        Empleado empleado = empleadoRepository.findById(id);
        if (empleado != null) {
            empleado.setNombresApellidos(empleadoDetails.getNombresApellidos());
            empleado.setIdentificacion(empleadoDetails.getIdentificacion());
            empleado.setCorreoElectronico(empleadoDetails.getCorreoElectronico());
            empleado.setDependencia(empleadoDetails.getDependencia());
            
            empleadoRepository.update(empleado);
            return new ResponseEntity<>("Empleado actualizado", HttpStatus.OK);
        }
        return new ResponseEntity<>("Empleado no encontrado", HttpStatus.NOT_FOUND);
    }
    
    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmpleado(@PathVariable("id") Long id) {
        try {
            int result = empleadoRepository.deleteById(id);
            if (result == 0) return new ResponseEntity<>("No encontrado", HttpStatus.NOT_FOUND);
            return new ResponseEntity<>("Eliminado exitosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al eliminar", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
