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
public class Dia_de_Spa {

    private int codPack;
    private LocalDateTime fechaHora;
    private String preferencias;
    private Cliente cliente;
    private boolean estado;
    private double monto;
    private List<Sesion> sesiones;

    public Dia_de_Spa(int codPack, LocalDateTime fechaHora, String preferencias, Cliente cliente, boolean estado, double monto, List<Sesion> sesiones) {
        this.codPack = codPack;
        this.fechaHora = fechaHora;
        this.preferencias = preferencias;
        this.cliente = cliente;
        this.estado = estado;
        this.monto = monto;
        this.sesiones = sesiones;
    }

    public int getCodPack() {
        return codPack;
    }

    public void setCodPack(int CodPack) {
        this.codPack = CodPack;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getPreferencias() {
        return preferencias;
    }

    public void setPreferencias(String preferencias) {
        this.preferencias = preferencias;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public List<Sesion> getSesiones() {
        return sesiones;
    }

    public void setSesiones(List<Sesion> sesiones) {
        this.sesiones = sesiones;
    }

}
