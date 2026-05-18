package Clases;

import java.io.Serializable;
import java.time.LocalTime;

public class HorarioEmpleado extends Horario implements Serializable {

    public HorarioEmpleado() {
    }

    public HorarioEmpleado(int idHorario, String nombreHorario, String _diaSemana, LocalTime _horarioInicio, LocalTime _horaFin) {
        super(idHorario, nombreHorario, _diaSemana, _horarioInicio, _horaFin);
    }

	
        
        
	
        @Override
	public String toString() {
		return super.toString();
	}
}
