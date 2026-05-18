package Clases;

import java.io.Serializable;
import java.util.Date;

public class Boleto implements Serializable {
	private int _idBoleto;
	private double _precioBoleto;
        private Date _fechaCompra;
	private Date _fechaValidezBoleto;
        private String _tipoDeBoleto;
        private String _descripcionBoleto;
	
	public Boleto() {
		super();
	}

    public Boleto(int _idBoleto, double _precioBoleto, Date _fechaCompra, Date _fechaValidezBoleto, String _tipoDeBoleto, String _descripcionBoleto) {
        this._idBoleto = _idBoleto;
        this._precioBoleto = _precioBoleto;
        this._fechaCompra = _fechaCompra;
        this._fechaValidezBoleto = _fechaValidezBoleto;
        this._tipoDeBoleto = _tipoDeBoleto;
        this._descripcionBoleto = _descripcionBoleto;
    }

    public int getIdBoleto() {
        return _idBoleto;
    }

    public void setIdBoleto(int _idBoleto) {
        this._idBoleto = _idBoleto;
    }

    public double getPrecioBoleto() {
        return _precioBoleto;
    }

    public void setPrecioBoleto(double _precioBoleto) {
        this._precioBoleto = _precioBoleto;
    }

    public Date getFechaCompra() {
        return _fechaCompra;
    }

    public void setFechaCompra(Date _fechaCompra) {
        this._fechaCompra = _fechaCompra;
    }

    public Date getFechaValidezBoleto() {
        return _fechaValidezBoleto;
    }

    public void setFechaValidezBoleto(Date _fechaValidezBoleto) {
        this._fechaValidezBoleto = _fechaValidezBoleto;
    }

    public String getTipoDeBoleto() {
        return _tipoDeBoleto;
    }

    public void setTipoDeBoleto(String _tipoDeBoleto) {
        this._tipoDeBoleto = _tipoDeBoleto;
    }

    public String getDescripcionBoleto() {
        return _descripcionBoleto;
    }

    public void setDescripcionBoleto(String _descripcionBoleto) {
        this._descripcionBoleto = _descripcionBoleto;
    }

    

    

        

	@Override
	public String toString() {
		return "\nId del Boleto: " + _idBoleto + "\nPrecio del boleto: " + _precioBoleto + "\nFecha de validez del boleto: "
				+ _fechaValidezBoleto;
	}
	
	
}
