package Clases;

import java.time.LocalTime;

public class HorarioAtraccion extends Horario {
	private LocalTime tiempoEspera;

	public HorarioAtraccion() {
		super();
	}

    public HorarioAtraccion(LocalTime tiempoEspera) {
        this.tiempoEspera = tiempoEspera;
    }

    public HorarioAtraccion(LocalTime tiempoEspera, int idHorario, String nombreHorario, String _diaSemana, LocalTime _horarioInicio, LocalTime _horaFin) {
        super(idHorario, nombreHorario, _diaSemana, _horarioInicio, _horaFin);
        this.tiempoEspera = tiempoEspera;
    }

    public LocalTime getTiempoEspera() {
        return tiempoEspera;
    }

    public void setTiempoEspera(LocalTime tiempoEspera) {
        this.tiempoEspera = tiempoEspera;
    }

    @Override
    public String toString() {
        return super.toString() + "HorarioAtraccion{" + "tiempoEspera=" + tiempoEspera + '}';
    }

        
	

}
