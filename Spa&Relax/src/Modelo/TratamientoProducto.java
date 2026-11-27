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
public class TratamientoProducto {
    
    private Tratamiento codTratamieto; 
    private Producto codProducto; 

    public TratamientoProducto(Tratamiento codTratamieto, Producto codProducto) {
        this.codTratamieto = codTratamieto;
        this.codProducto = codProducto;
    }

    public Tratamiento getCodTratamieto() {
        return codTratamieto;
    }

    public void setCodTratamieto(Tratamiento codTratamieto) {
        this.codTratamieto = codTratamieto;
    }

    public Producto getCodProducto() {
        return codProducto;
    }

    public void setCodProducto(Producto codProducto) {
        this.codProducto = codProducto;
    }
    
}
