/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Wilson Daniel Avila
 */
public class TipoAtraccion implements Serializable {
    private int _idTipoAtraccion;
    private String _nombreTipoAtraccion;
    private String _descripcionTipoAtraccion;
    private Date _fechaRegistro;

    public TipoAtraccion() {
    }

    public TipoAtraccion(int _idTipoAtraccion, String _nombreTipoAtraccion, String _descripcionTipoAtraccion, Date _fechaRegistro) {
        this._idTipoAtraccion = _idTipoAtraccion;
        this._nombreTipoAtraccion = _nombreTipoAtraccion;
        this._descripcionTipoAtraccion = _descripcionTipoAtraccion;
        this._fechaRegistro = _fechaRegistro;
    }

    public int getIdTipoAtraccion() {
        return _idTipoAtraccion;
    }

    public void setIdTipoAtraccion(int _idTipoAtraccion) {
        this._idTipoAtraccion = _idTipoAtraccion;
    }

    public String getNombreTipoAtraccion() {
        return _nombreTipoAtraccion;
    }

    public void setNombreTipoAtraccion(String _nombreTipoAtraccion) {
        this._nombreTipoAtraccion = _nombreTipoAtraccion;
    }

    public String getDescripcionTipoAtraccion() {
        return _descripcionTipoAtraccion;
    }

    public void setDescripcionTipoAtraccion(String _descripcionTipoAtraccion) {
        this._descripcionTipoAtraccion = _descripcionTipoAtraccion;
    }

    public Date getFechaRegistro() {
        return _fechaRegistro;
    }

    public void setFechaRegistro(Date _fechaRegistro) {
        this._fechaRegistro = _fechaRegistro;
    }

    @Override
    public String toString() {
        return "TipoAtraccion{" + "_idTipoAtraccion=" + _idTipoAtraccion + ", _nombreTipoAtraccion=" + _nombreTipoAtraccion + ", _descripcionTipoAtraccion=" + _descripcionTipoAtraccion + ", _fechaRegistro=" + _fechaRegistro + '}';
    }
    
    
    
    
}
