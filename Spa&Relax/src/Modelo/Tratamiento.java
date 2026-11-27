/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author carri
 */
public class Tratamiento {

    private int codTratamiento;
    private String nombre;
    private String tipo;
    private String detalle;  
    private int duracion;
    private double costo;
    private boolean activo; 
    private List<Producto> productos;

    public Tratamiento(int codTratamiento, String nombre, String tipo,String detalle,  int duracion, double costo, boolean activo, List<Producto> productos) {
        this.codTratamiento = codTratamiento;
        this.nombre = nombre;
        this.tipo = tipo;
        this.detalle = detalle; 
        this.duracion = duracion;
        this.costo = costo;
        this.activo = activo;
        this.productos = productos;
    }

    

    public int getCodTratamiento() {
        return codTratamiento;
    }

    public void setCodTratamiento(int codTratamiento) {
        this.codTratamiento = codTratamiento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

}
