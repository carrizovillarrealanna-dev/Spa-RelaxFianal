/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

import java.time.LocalDateTime;

/**
 *
 * @author carri
 */
public class SesionInstalacion {
    private Sesion codSesion; 
    private Instalacion codInstal; 
    private LocalDateTime fechaHoraI; 
    private LocalDateTime fechaHoraF; 

    public SesionInstalacion(Sesion codSesion, Instalacion codInstal, LocalDateTime fechaHoraI, LocalDateTime fechaHoraF) {
        this.codSesion = codSesion;
        this.codInstal = codInstal;
        this.fechaHoraI = fechaHoraI;
        this.fechaHoraF = fechaHoraF;
    }

    public Sesion getCodSesion() {
        return codSesion;
    }

    public void setCodSesion(Sesion codSesion) {
        this.codSesion = codSesion;
    }

    public Instalacion getCodInstal() {
        return codInstal;
    }

    public void setCodInstal(Instalacion codInstal) {
        this.codInstal = codInstal;
    }

    public LocalDateTime getFechaHoraI() {
        return fechaHoraI;
    }

    public void setFechaHoraI(LocalDateTime fechaHoraI) {
        this.fechaHoraI = fechaHoraI;
    }

    public LocalDateTime getFechaHoraF() {
        return fechaHoraF;
    }

    public void setFechaHoraF(LocalDateTime fechaHoraF) {
        this.fechaHoraF = fechaHoraF;
    }
    
}
