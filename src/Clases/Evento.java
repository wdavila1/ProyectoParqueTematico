package Clases;

import java.io.Serializable;
import java.time.LocalTime;
import java.util.Date;

public class Evento implements Serializable{
	private int _idEvento;
	private String _nombreEvento;
	private LocalTime _duracionEvento; 
	private Date _fechaEvento;
        private String _descripcion;
	
	public Evento() {
		super();
	}

    public Evento(int _idEvento, String _nombreEvento, LocalTime _duracionEvento, Date _fechaEvento, String _descripcion) {
        this._idEvento = _idEvento;
        this._nombreEvento = _nombreEvento;
        this._duracionEvento = _duracionEvento;
        this._fechaEvento = _fechaEvento;
        this._descripcion = _descripcion;
    }

    public int getIdEvento() {
        return _idEvento;
    }

    public void setIdEvento(int _idEvento) {
        this._idEvento = _idEvento;
    }

    public String getNombreEvento() {
        return _nombreEvento;
    }

    public void setNombreEvento(String _nombreEvento) {
        this._nombreEvento = _nombreEvento;
    }

    public LocalTime getDuracionEvento() {
        return _duracionEvento;
    }

    public void setDuracionEvento(LocalTime _duracionEvento) {
        this._duracionEvento = _duracionEvento;
    }

    public Date getFechaEvento() {
        return _fechaEvento;
    }

    public void setFechaEvento(Date _fechaEvento) {
        this._fechaEvento = _fechaEvento;
    }

    public String getDescripcion() {
        return _descripcion;
    }

    public void setDescripcion(String _descripcion) {
        this._descripcion = _descripcion;
    }

    @Override
    public String toString() {
        return "Evento{" + "_idEvento=" + _idEvento + ", _nombreEvento=" + _nombreEvento + ", _duracionEvento=" + _duracionEvento + ", _fechaEvento=" + _fechaEvento + ", _descripcion=" + _descripcion + '}';
    }
        
   
}
