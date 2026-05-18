/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestiones;

import Clases.HorarioAtraccion;
import Util.AdminFechas;
import Util.AdminPDF;
import java.io.Serializable;
import java.util.LinkedList;

/**
 *
 * @author Wilson Daniel Avila
 */
public class GestorHorarioAtraccion implements Serializable {
    
        //Atributo
            private LinkedList<HorarioAtraccion> _lstHorarioAtraccion =new LinkedList<>();

        //Constructores

        public GestorHorarioAtraccion() {
            super();
        }

        public GestorHorarioAtraccion(LinkedList<HorarioAtraccion> _lstHorarioAtraccion) {
                    super();
                    this._lstHorarioAtraccion = _lstHorarioAtraccion;
            }
        
        //Get y set

    public LinkedList<HorarioAtraccion> getLstHorarioAtraccion() {
        return _lstHorarioAtraccion;
    }

    public void setLstHorarioAtraccion(LinkedList<HorarioAtraccion> _lstHorarioAtraccion) {
        this._lstHorarioAtraccion = _lstHorarioAtraccion;
    }

       
        
        //CRUD
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para agregar un Visitante a la coleccion
	 * @param hEmp a agregar
	 * @return true si se agrego correctamente y false si no
	 */
        
        public boolean AgregarHorarioAtraccion(HorarioAtraccion hEmp) {
		this._lstHorarioAtraccion.add(hEmp);
		return true;
	}
	
	

	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para modificar un visitante de la coleccion
	 * @param posicion del cliente en la coleccion
	 * @param hEmpModificar se modificara en la coleccion
	 * @return true si se modifico correctamente y false si no
	 */
	public boolean ModificarHorarioAtraccion(HorarioAtraccion hEmpModificar, int posicion) {
		this._lstHorarioAtraccion.set(posicion, hEmpModificar);
		return true;
	}
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para eliminar un visitante de la coleccion
	 * @param indice del visitante a eliminar
	 * @return true si se elimino correctamente y false si no
	 */
	public boolean Eliminar(int indice){
            this._lstHorarioAtraccion.remove(indice);
            return true;
        }
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para buscar un visitante en la coleccion
	 * @param codigoHorarioAtraccion del visitante que se esta buscando
	 * @return "-1" si no se encontro el visitante y la posicion en la coleccion si se encontro
	 */
	 public HorarioAtraccion buscarPorCodigo(int codigoHorarioAtraccion){
            HorarioAtraccion HorarioAtraccionEncontrado=null;
            for(int i=0;i<this._lstHorarioAtraccion.size();i++){
                if(this._lstHorarioAtraccion.get(i).getIdHorario()==codigoHorarioAtraccion){
                    HorarioAtraccionEncontrado=this._lstHorarioAtraccion.get(i);
                    break;
                }
            }
            return HorarioAtraccionEncontrado;
        }
         
         public int getIndicePorCodigo(int codigo){
            int indice=-1;
            for(int i=0;i<this._lstHorarioAtraccion.size();i++){
                if(this._lstHorarioAtraccion.get(i).getIdHorario()==codigo){
                    indice=i;
                    break;
                }
            }
            return indice;
        }
         
         /**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para imprimir la coleccion en la consola
	 */
	public void imprimirTodos() {
		for(int i=0; i<_lstHorarioAtraccion.size(); i++) {
			System.out.println(_lstHorarioAtraccion.get(i));
		}
	}
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para buscar un visitante de la coleccion
	 * @param indice que ocupa en la coleccion
	 * @return el objeto cliente de la posicion ingresada de la coleccion
	 */
	public HorarioAtraccion getHorarioAtraccionPorIndice(int indice) {
		return _lstHorarioAtraccion.get(indice);
	}
        
        public String[] getDataArraycboxHorarioAtraccion(){
            String[] array=new String[_lstHorarioAtraccion.size()];
            for(int i=0;i<_lstHorarioAtraccion.size();i++){
                array[i]=_lstHorarioAtraccion.get(i).getNombreHorario(); 
            }
            return array;
        }
        
        
        
        
        
        
        public Object[][] getDataArray(){
            Object[][] array=new Object[_lstHorarioAtraccion.size()][6];
            for(int i=0;i<_lstHorarioAtraccion.size();i++){
                array[i][0]=_lstHorarioAtraccion.get(i).getIdHorario();
                array[i][1]=_lstHorarioAtraccion.get(i).getNombreHorario();
                array[i][2]=_lstHorarioAtraccion.get(i).getDiaSemana();
                array[i][3]=AdminFechas.timeToString(_lstHorarioAtraccion.get(i).getHorarioInicio());
                array[i][4]=AdminFechas.timeToString(_lstHorarioAtraccion.get(i).getHoraFin());
                array[i][5]=AdminFechas.timeToString(_lstHorarioAtraccion.get(i).getTiempoEspera());
             }
            return array;
        }
    
        public String getInfoReporteCSV(){
            String resultado="ID Horario ; Nombre Horario ; Dia(s) Semana ; Hora de Inicio ; Hora Final ; Tiempo Espera ;\n";
            for (int i=0; i<_lstHorarioAtraccion.size(); i++){
                resultado +=_lstHorarioAtraccion.get(i).getIdHorario()+";"+   
                        _lstHorarioAtraccion.get(i).getNombreHorario()+";"+
                        _lstHorarioAtraccion.get(i).getDiaSemana()+";"+
                        _lstHorarioAtraccion.get(i).getHorarioInicio()+";"+
                        _lstHorarioAtraccion.get(i).getHoraFin()+";"+
                        _lstHorarioAtraccion.get(i).getTiempoEspera()+";"+
                        "\n";
            }
            return resultado;
        }
        
        public void generarReportePDF() {
        String[] headers = {"ID Horario", "Nombre Horario", "Dia(s) Semana", "Hora de Inicio", "Hora Final", "Tiempo Espera"};
        Object[][] data = new Object[_lstHorarioAtraccion.size()][headers.length];
        int i = 0;
        for (HorarioAtraccion hAtra : _lstHorarioAtraccion) {
            data[i][0] = hAtra.getIdHorario();
            data[i][1] = hAtra.getNombreHorario();
            data[i][2] = hAtra.getDiaSemana();
            data[i][3] = AdminFechas.timeToString(hAtra.getHorarioInicio());
            data[i][4] = AdminFechas.timeToString(hAtra.getHoraFin());
            data[i][5] = AdminFechas.timeToString(hAtra.getTiempoEspera());
            i++;
        }
        AdminPDF adminPDF = new AdminPDF();
        adminPDF.setNombreArchivo("Reporte de Horarios de Atraccion");
        adminPDF.exportarPDF(headers, data, "Reporte de Horarios de Atraccion");
    }
        
        public String getInfoReporteTXT(){
            String _resultado="ID Horario \t |   Nombre Horario \t |  Dia(s) Semana \t|  Hora de Inicio \t|  Hora Final \t|  Tiempo Espera \t| \n";
            for(int i=0; i<_lstHorarioAtraccion.size(); i++) {
                _resultado+="__________________________________________________________________________________________________________________\n";
		_resultado +=_lstHorarioAtraccion.get(i).getIdHorario()+"\t |"+
                            _lstHorarioAtraccion.get(i).getNombreHorario()+"\t |" +
                            _lstHorarioAtraccion.get(i).getDiaSemana()+"\t |" + 
                            AdminFechas.timeToString(_lstHorarioAtraccion.get(i).getHorarioInicio())+"\t |" +
                            AdminFechas.timeToString(_lstHorarioAtraccion.get(i).getHoraFin())+ "\t |" +
                            AdminFechas.timeToString(_lstHorarioAtraccion.get(i).getTiempoEspera())+"\n";
            }
            return _resultado;
        }
}
