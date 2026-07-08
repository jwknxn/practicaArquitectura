
package com.mycompany.practicaarquitectura.modelo;

public class Persona implements Humano{
    private String nombre;
    private String apellido;
    private String cedula;
    private Direccion direccion;

    public Persona() {
    }

    public Persona(String nombre, String apellido, String cedula, Direccion direccion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula)throws CedException {
        Validacion.validar(cedula);
        this.cedula = cedula;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "Persona{" + "nombre=" + nombre + ", apellido=" + apellido + ", cedula=" + cedula + ", direccion=" + direccion + '}';
    }

    
    @Override
    public void identificacion() {
        System.out.println("Clase Persona");
    }
    
}
