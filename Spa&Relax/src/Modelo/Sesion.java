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
public class Sesion {
   private int codSesion;
private LocalDateTime fechaHoraI;
private LocalDateTime fechaHoraF;
private Dia_de_Spa dia_De_Spa;
private boolean estado;
    private Tratamiento tratamiento ; 
    private Masajista matricula;
    private Consultorio consultorio; 
   private List<Instalacion> instalaciones;  
   
     public Sesion(int codSesion, LocalDateTime fechaHoraI, LocalDateTime fechaHoraF, Dia_de_Spa dia_De_Spa, boolean estado, Tratamiento tratamiento, Masajista matricula, Consultorio consultorio, List<Instalacion> instalaciones) {
        this.codSesion = codSesion;
        this.fechaHoraI = fechaHoraI;
        this.fechaHoraF = fechaHoraF;
        this.dia_De_Spa = dia_De_Spa;
        this.estado = estado;
        this.tratamiento = tratamiento;
        this.matricula = matricula;
        this.consultorio = consultorio;
        this.instalaciones = instalaciones;
    }

    public int getCodSesion() {
        return codSesion;
    }

    public void setCodSesion(int codSesion) {
        this.codSesion = codSesion;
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

    public Dia_de_Spa getDia_De_Spa() {
        return dia_De_Spa;
    }

    public void setDia_De_Spa(Dia_de_Spa dia_De_Spa) {
        this.dia_De_Spa = dia_De_Spa;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public Tratamiento getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(Tratamiento tratamiento) {
        this.tratamiento = tratamiento;
    }

    public Masajista getMatricula() {
        return matricula;
    }

    public void setMatricula(Masajista matricula) {
        this.matricula = matricula;
    }

    public Consultorio getConsultorio() {
        return consultorio;
    }

    public void setConsultorio(Consultorio consultorio) {
        this.consultorio = consultorio;
    }

    public List<Instalacion> getIntalaciones() {
        return instalaciones;
    }

    public void setIntalaciones(List<Instalacion> intalaciones) {
        this.instalaciones = intalaciones;
    }
  


 
    
    

} 
