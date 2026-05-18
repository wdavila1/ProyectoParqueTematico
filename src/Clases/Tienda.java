package Clases;

import java.io.Serializable;
import java.util.Date;

public class Tienda implements Serializable {
	private int _idTiendad;
	private String _nombreTienda;
        private Date _fechaRegistroTienda;
        private String _descripcionTienda;
	
	
	public Tienda() {
		super();
	}

    public Tienda(int _idTiendad, String _nombreTienda, Date _fechaRegistroTienda, String _descripcionTienda) {
        this._idTiendad = _idTiendad;
        this._nombreTienda = _nombreTienda;
        this._fechaRegistroTienda = _fechaRegistroTienda;
        this._descripcionTienda = _descripcionTienda;
    }

    

    public int getIdTiendad() {
        return _idTiendad;
    }

    public void setIdTiendad(int _idTiendad) {
        this._idTiendad = _idTiendad;
    }

    public String getNombreTienda() {
        return _nombreTienda;
    }

    public void setNombreTienda(String _nombreTienda) {
        this._nombreTienda = _nombreTienda;
    }

    public Date getFechaRegistroTienda() {
        return _fechaRegistroTienda;
    }

    public void setFechaRegistroTienda(Date _fechaRegistroTienda) {
        this._fechaRegistroTienda = _fechaRegistroTienda;
    }

    public String getDescripcionTienda() {
        return _descripcionTienda;
    }

    public void setDescripcionTienda(String _descripcionTienda) {
        this._descripcionTienda = _descripcionTienda;
    }
    
    

    @Override
    public String toString() {
        return "Tienda{" + "_idTiendad=" + _idTiendad + ", _nombreTienda=" + _nombreTienda + ", _fechaRegistroTienda=" + _fechaRegistroTienda + '}';
    }	
}
