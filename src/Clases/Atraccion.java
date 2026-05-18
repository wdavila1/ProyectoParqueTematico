package Clases;

import java.io.Serializable;
import java.time.LocalTime;

public class Atraccion implements Serializable {
	 private int _idAtraccion;
	 private String _nombreAtraccion;
	 private TipoAtraccion _TipoAtraccion;
	 private int _capaciMaxPersonas;
	 private LocalTime _tiempoDuraciónAtraccion;
	 private HorarioAtraccion _horarioAtraccion;
	
	 public Atraccion() {
		super();
	}

    public Atraccion(int _idAtraccion, String _nombreAtraccion, TipoAtraccion _TipoAtraccion, int _capaciMaxPersonas, LocalTime _tiempoDuraciónAtraccion, HorarioAtraccion _horarioAtraccion) {
        this._idAtraccion = _idAtraccion;
        this._nombreAtraccion = _nombreAtraccion;
        this._TipoAtraccion = _TipoAtraccion;
        this._capaciMaxPersonas = _capaciMaxPersonas;
        this._tiempoDuraciónAtraccion = _tiempoDuraciónAtraccion;
        this._horarioAtraccion = _horarioAtraccion;
    }

    public int getIdAtraccion() {
        return _idAtraccion;
    }

    public void setIdAtraccion(int _idAtraccion) {
        this._idAtraccion = _idAtraccion;
    }

    public String getNombreAtraccion() {
        return _nombreAtraccion;
    }

    public void setNombreAtraccion(String _nombreAtraccion) {
        this._nombreAtraccion = _nombreAtraccion;
    }

    public TipoAtraccion getTipoAtraccion() {
        return _TipoAtraccion;
    }

    public void setTipoAtraccion(TipoAtraccion _TipoAtraccion) {
        this._TipoAtraccion = _TipoAtraccion;
    }

    public int getCapaciMaxPersonas() {
        return _capaciMaxPersonas;
    }

    public void setCapaciMaxPersonas(int _capaciMaxPersonas) {
        this._capaciMaxPersonas = _capaciMaxPersonas;
    }

    public LocalTime getTiempoDuraciónAtraccion() {
        return _tiempoDuraciónAtraccion;
    }

    public void setTiempoDuraciónAtraccion(LocalTime _tiempoDuraciónAtraccion) {
        this._tiempoDuraciónAtraccion = _tiempoDuraciónAtraccion;
    }

    public HorarioAtraccion getHorarioAtraccion() {
        return _horarioAtraccion;
    }

    public void setHorarioAtraccion(HorarioAtraccion _horarioAtraccion) {
        this._horarioAtraccion = _horarioAtraccion;
    }

    

	

	  //ToString

    @Override
    public String toString() {
        return "Atraccion{" + "_idAtraccion=" + _idAtraccion + ", _nombreAtraccion=" + _nombreAtraccion + ", _TipoAtraccion=" + _TipoAtraccion + ", _capaciMaxPersonas=" + _capaciMaxPersonas + ", _tiempoDuraci\u00f3nAtraccion=" + _tiempoDuraciónAtraccion + ", _horarioAtraccion=" + _horarioAtraccion + '}';
    }
	  
	 
	  
	  
}
