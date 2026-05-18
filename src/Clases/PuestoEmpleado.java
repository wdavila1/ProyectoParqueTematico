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
public class PuestoEmpleado implements Serializable {
    private int _idPuesto;
    private String _nombrePuesto;
    private Date fechaRegistro;
    private double salario;
    private String _tipoDeContrato;

    public PuestoEmpleado() {
    }

    public PuestoEmpleado(int _idPuesto, String _nombrePuesto, Date fechaRegistro, double salario, String _tipoDeContrato) {
        this._idPuesto = _idPuesto;
        this._nombrePuesto = _nombrePuesto;
        this.fechaRegistro = fechaRegistro;
        this.salario = salario;
        this._tipoDeContrato = _tipoDeContrato;
    }

    
    public String getNombrePuesto() {
        return _nombrePuesto;
    }

    public void setNombrePuesto(String _nombrePuesto) {
        this._nombrePuesto = _nombrePuesto;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getTipoDeContrato() {
        return _tipoDeContrato;
    }

    public void setTipoDeContrato(String _tipoDeContrato) {
        this._tipoDeContrato = _tipoDeContrato;
    }

    public int getIdPuesto() {
        return _idPuesto;
    }

    public void setIdPuesto(int _idPuesto) {
        this._idPuesto = _idPuesto;
    }

    @Override
    public String toString() {
        return "PuestoEmpleado{" + "_idPuesto=" + _idPuesto + ", _nombrePuesto=" + _nombrePuesto + ", fechaRegistro=" + fechaRegistro + ", salario=" + salario + ", _tipoDeContrato=" + _tipoDeContrato + '}';
    }
  
}
