package com.empleado.gestionempleado.model;

public class Empleado {
    
    private Long id;
    private String nombresApellidos;
    private String identificacion;
    private String correoElectronico;
    private String dependencia;
    
    // Constructores
    public Empleado() {}
    
    public Empleado(Long id, String nombresApellidos, String identificacion, 
                   String correoElectronico, String dependencia) {
        this.id = id;
        this.nombresApellidos = nombresApellidos;
        this.identificacion = identificacion;
        this.correoElectronico = correoElectronico;
        this.dependencia = dependencia;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNombresApellidos() { return nombresApellidos; }
    public void setNombresApellidos(String nombresApellidos) { this.nombresApellidos = nombresApellidos; }
    
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }
    
    public String getCorreoElectronico() { return correoElectronico; }
    public void setCorreoElectronico(String correoElectronico) { this.correoElectronico = correoElectronico; }
    
    public String getDependencia() { return dependencia; }
    public void setDependencia(String dependencia) { this.dependencia = dependencia; }
}
