package Clases;

import java.io.Serializable;
import java.time.LocalTime;

public class Horario implements Serializable{
	private int idHorario;
        private String nombreHorario;
	private String _diaSemana;
	private LocalTime _horarioInicio;
	private LocalTime _horaFin;
	
	public Horario() {
		super();
	}

    public Horario(int idHorario, String nombreHorario, String _diaSemana, LocalTime _horarioInicio, LocalTime _horaFin) {
        this.idHorario = idHorario;
        this.nombreHorario = nombreHorario;
        this._diaSemana = _diaSemana;
        this._horarioInicio = _horarioInicio;
        this._horaFin = _horaFin;
    }

    

    public int getIdHorario() {
        return idHorario;
    }

    public void setIdHorario(int idHorario) {
        this.idHorario = idHorario;
    }

    public String getNombreHorario() {
        return nombreHorario;
    }

    public void setNombreHorario(String nombreHorario) {
        this.nombreHorario = nombreHorario;
    }

    public String getDiaSemana() {
        return _diaSemana;
    }

    public void setDiaSemana(String _diaSemana) {
        this._diaSemana = _diaSemana;
    }

    public LocalTime getHorarioInicio() {
        return _horarioInicio;
    }

    public void setHorarioInicio(LocalTime _horarioInicio) {
        this._horarioInicio = _horarioInicio;
    }

    public LocalTime getHoraFin() {
        return _horaFin;
    }

    public void setHoraFin(LocalTime _horaFin) {
        this._horaFin = _horaFin;
    }

    @Override
    public String toString() {
        return "Horario{" + "idHorario=" + idHorario + ", nombreHorario=" + nombreHorario + ", _diaSemana=" + _diaSemana + ", _horarioInicio=" + _horarioInicio + ", _horaFin=" + _horaFin + '}';
    }	
}
