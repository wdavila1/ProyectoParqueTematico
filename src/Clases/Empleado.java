package Clases;

import java.io.Serializable;
import java.util.Date;


public class Empleado extends Persona implements Serializable{
        private String _genero;
	private String _telefono;
        private String _email;
        private PuestoEmpleado _puestoEmpleado;
        private Date fechaDeRegistro;
	private HorarioEmpleado _horarioEmpleado;
        private int indiceTipoEmpleado;
	
	public Empleado() {
		super();
	}

    public Empleado(String _genero, String _telefono, String _email, PuestoEmpleado _puestoEmpleado, Date fechaDeRegistro, HorarioEmpleado _horarioEmpleado, int indiceTipoEmpleado) {
        this._genero = _genero;
        this._telefono = _telefono;
        this._email = _email;
        this._puestoEmpleado = _puestoEmpleado;
        this.fechaDeRegistro = fechaDeRegistro;
        this._horarioEmpleado = _horarioEmpleado;
        this.indiceTipoEmpleado = indiceTipoEmpleado;
    }

    public Empleado(String _genero, String _telefono, String _email, PuestoEmpleado _puestoEmpleado, Date fechaDeRegistro, HorarioEmpleado _horarioEmpleado, int indiceTipoEmpleado, int _id, String _nombres, String _apellidos, int _edad) {
        super(_id, _nombres, _apellidos, _edad);
        this._genero = _genero;
        this._telefono = _telefono;
        this._email = _email;
        this._puestoEmpleado = _puestoEmpleado;
        this.fechaDeRegistro = fechaDeRegistro;
        this._horarioEmpleado = _horarioEmpleado;
        this.indiceTipoEmpleado = indiceTipoEmpleado;
    }

    

    

    public String getGenero() {
        return _genero;
    }

    public void setGenero(String _genero) {
        this._genero = _genero;
    }

    public String getTelefono() {
        return _telefono;
    }

    public void setTelefono(String _telefono) {
        this._telefono = _telefono;
    }

    public String getEmail() {
        return _email;
    }

    public void setEmail(String _email) {
        this._email = _email;
    }

    public PuestoEmpleado getPuestoEmpleado() {
        return _puestoEmpleado;
    }

    public void setPuestoEmpleado(PuestoEmpleado _puestoEmpleado) {
        this._puestoEmpleado = _puestoEmpleado;
    }

    public Date getFechaDeRegistro() {
        return fechaDeRegistro;
    }

    public void setFechaDeRegistro(Date fechaDeRegistro) {
        this.fechaDeRegistro = fechaDeRegistro;
    }

    public HorarioEmpleado getHorarioEmpleado() {
        return _horarioEmpleado;
    }

    public void setHorarioEmpleado(HorarioEmpleado _horarioEmpleado) {
        this._horarioEmpleado = _horarioEmpleado;
    }

    public int getIndiceTipoEmpleado() {
        return indiceTipoEmpleado;
    }

    public void setIndiceTipoEmpleado(int indiceTipoEmpleado) {
        this.indiceTipoEmpleado = indiceTipoEmpleado;
    }

    

	@Override
	public String toString() {
		return super.toString() + "\nPuesto del empleado: " + _puestoEmpleado + "\nHorarios: " + _horarioEmpleado;
	}
	

}