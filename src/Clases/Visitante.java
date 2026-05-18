package Clases;

import java.io.Serializable;
import java.util.Date;

public class Visitante extends Persona implements Serializable{
	private int _alturaVisitante;
	private int _pesoVisitante;
        private Date fechaRegistro;
        private Boleto _tipoBoleto;
        private String _genero;
	
	public Visitante() {
		super();
	}

    public Visitante(int _alturaVisitante, int _pesoVisitante, Date fechaRegistro, Boleto _tipoBoleto, String _genero) {
        this._alturaVisitante = _alturaVisitante;
        this._pesoVisitante = _pesoVisitante;
        this.fechaRegistro = fechaRegistro;
        this._tipoBoleto = _tipoBoleto;
        this._genero = _genero;
    }

    public Visitante(int _alturaVisitante, int _pesoVisitante, Date fechaRegistro, Boleto _tipoBoleto, String _genero, int _id, String _nombres, String _apellidos, int _edad) {
        super(_id, _nombres, _apellidos, _edad);
        this._alturaVisitante = _alturaVisitante;
        this._pesoVisitante = _pesoVisitante;
        this.fechaRegistro = fechaRegistro;
        this._tipoBoleto = _tipoBoleto;
        this._genero = _genero;
    }

    public String getGenero() {
        return _genero;
    }

    public void setGenero(String _genero) {
        this._genero = _genero;
    }

   

    public Boleto getTipoBoleto() {
        return _tipoBoleto;
    }

    public void setTipoBoleto(Boleto _tipoBoleto) {
        this._tipoBoleto = _tipoBoleto;
    }

    

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

        
        
	public int get_alturaVisitante() {
		return _alturaVisitante;
	}

	public void set_alturaVisitante(int _alturaVisitante) {
		this._alturaVisitante = _alturaVisitante;
	}

	public int get_pesoVisitante() {
		return _pesoVisitante;
	}

	public void set_pesoVisitante(int _pesoVisitante) {
		this._pesoVisitante = _pesoVisitante;
	}
	
	@Override
	public String toString() {
		return super.toString() + "\nAltura del visitante: " + _alturaVisitante + "\nPeso del visitante: " + _pesoVisitante +
                        "\nFecha de Registro: " + fechaRegistro;
	}

}
