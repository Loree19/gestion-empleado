package com.empleado.gestionempleado.repository;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.IncorrectResultSizeDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.empleado.gestionempleado.model.Empleado;

@Repository
public class EmpleadoRepositoryImpl implements EmpleadoRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    @Override
    public int save(Empleado empleado) {
        String sql = "INSERT INTO empleados (nombres_apellidos, identificacion, correo_electronico, dependencia) VALUES (?, ?, ?, ?)";
        return jdbcTemplate.update(sql, 
            empleado.getNombresApellidos(),
            empleado.getIdentificacion(),
            empleado.getCorreoElectronico(),
            empleado.getDependencia());
    }
    
    @Override
    public Empleado findById(Long id) {
        try {
            String sql = "SELECT * FROM empleados WHERE id = ?";
            return jdbcTemplate.queryForObject(sql, 
                BeanPropertyRowMapper.newInstance(Empleado.class), id);
        } catch (IncorrectResultSizeDataAccessException e) {
            return null;
        }
    }
    
    @Override
    public List<Empleado> findAll() {
        String sql = "SELECT * FROM empleados ORDER BY id";
        return jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Empleado.class));
    }
    
    @Override
    public int update(Empleado empleado) {
        String sql = "UPDATE empleados SET nombres_apellidos = ?, identificacion = ?, correo_electronico = ?, dependencia = ? WHERE id = ?";
        return jdbcTemplate.update(sql,
            empleado.getNombresApellidos(),
            empleado.getIdentificacion(),
            empleado.getCorreoElectronico(),
            empleado.getDependencia(),
            empleado.getId());
    }
    
    @Override
    public int deleteById(Long id) {
        String sql = "DELETE FROM empleados WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
    
    @Override
    public int deleteAll() {
        String sql = "DELETE FROM empleados";
        return jdbcTemplate.update(sql);
    }
}