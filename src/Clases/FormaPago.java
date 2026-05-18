package Clases;

import java.io.Serializable;
import java.util.Date;

public class FormaPago implements Serializable{
	private int _codigoFormaPago;
	private String _tipoPago;
        private String _descripcion;
	private Date _fechaRegistro;

    public FormaPago() {
    }

    public FormaPago(int _codigoFormaPago, String _tipoPago, String _descripcion, Date _fechaRegistro) {
        this._codigoFormaPago = _codigoFormaPago;
        this._tipoPago = _tipoPago;
        this._descripcion = _descripcion;
        this._fechaRegistro = _fechaRegistro;
    }

    public int getCodigoFormaPago() {
        return _codigoFormaPago;
    }

    public void setCodigoFormaPago(int _codigoFormaPago) {
        this._codigoFormaPago = _codigoFormaPago;
    }

    public String getTipoPago() {
        return _tipoPago;
    }

    public void setTipoPago(String _tipoPago) {
        this._tipoPago = _tipoPago;
    }

    public String getDescripcion() {
        return _descripcion;
    }

    public void setDescripcion(String _descripcion) {
        this._descripcion = _descripcion;
    }

    public Date getFechaRegistro() {
        return _fechaRegistro;
    }

    public void setFechaRegistro(Date _fechaRegistro) {
        this._fechaRegistro = _fechaRegistro;
    }

    @Override
    public String toString() {
        return "FormaPago{" + "_codigoFormaPago=" + _codigoFormaPago + ", _tipoPago=" + _tipoPago + ", _descripcion=" + _descripcion + ", _fechaRegistro=" + _fechaRegistro + '}';
    }
	   
}
