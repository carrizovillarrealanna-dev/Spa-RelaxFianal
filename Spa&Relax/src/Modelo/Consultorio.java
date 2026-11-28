/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

/**
 *
 * @author carri
 */
public  class Consultorio {
    private int nroConsul; 
    private String  usos; 
    private String equipamiento; 
    private boolean apto; 

    public Consultorio(int nroConsul, String usos, String equipamiento, boolean apto) {
        this.nroConsul = nroConsul;
        this.usos = usos;
        this.equipamiento = equipamiento;
        this.apto = apto;
    }

    public int getNroConsul() {
        return nroConsul;
    }

    public void setNroConsul(int nroConsul) {
        this.nroConsul = nroConsul;
    }

    public String getUsos() {
        return usos;
    }

    public void setUsos(String usos) {
        this.usos = usos;
    }

    public String getEquipamiento() {
        return equipamiento;
    }

    public void setEquipamiento(String equipamiento) {
        this.equipamiento = equipamiento;
    }

    public boolean isApto() {
        return apto;
    }

    public void setApto(boolean apto) {
        this.apto = apto;
    }
     
}
