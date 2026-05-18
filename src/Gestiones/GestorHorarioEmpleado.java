/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestiones;

import Clases.HorarioEmpleado;
import Util.AdminFechas;
import Util.AdminPDF;
import java.io.Serializable;
import java.util.LinkedList;

/**
 *
 * @author Wilson Daniel Avila
 */
public class GestorHorarioEmpleado implements Serializable {
    
        //Atributo
            private LinkedList<HorarioEmpleado> _lstHorarioEmpleado =new LinkedList<>();

        //Constructores

        public GestorHorarioEmpleado() {
            super();
        }

        public GestorHorarioEmpleado(LinkedList<HorarioEmpleado> _lstHorarioEmpleado) {
                    super();
                    this._lstHorarioEmpleado = _lstHorarioEmpleado;
            }
        
        //Get y set

        public LinkedList<HorarioEmpleado> getLstHorarioEmpleado() {
            return _lstHorarioEmpleado;
        }

        public void setLstHorarioEmpleado(LinkedList<HorarioEmpleado> _lstHorarioEmpleado) {
            this._lstHorarioEmpleado = _lstHorarioEmpleado;
        }
        
        //CRUD
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para agregar un Visitante a la coleccion
	 * @param hEmp a agregar
	 * @return true si se agrego correctamente y false si no
	 */
        
        public boolean AgregarHorarioEmpleado(HorarioEmpleado hEmp) {
		this._lstHorarioEmpleado.add(hEmp);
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
	public boolean ModificarHorarioEmpleado(HorarioEmpleado hEmpModificar, int posicion) {
		this._lstHorarioEmpleado.set(posicion, hEmpModificar);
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
            this._lstHorarioEmpleado.remove(indice);
            return true;
        }
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para buscar un visitante en la coleccion
	 * @param codigoHorarioEmpleado del visitante que se esta buscando
	 * @return "-1" si no se encontro el visitante y la posicion en la coleccion si se encontro
	 */
	 public HorarioEmpleado buscarPorCodigo(int codigoHorarioEmpleado){
            HorarioEmpleado HorarioEmpleadoEncontrado=null;
            for(int i=0;i<this._lstHorarioEmpleado.size();i++){
                if(this._lstHorarioEmpleado.get(i).getIdHorario()==codigoHorarioEmpleado){
                    HorarioEmpleadoEncontrado=this._lstHorarioEmpleado.get(i);
                    break;
                }
            }
            return HorarioEmpleadoEncontrado;
        }
         
         public int getIndicePorCodigo(int codigo){
            int indice=-1;
            for(int i=0;i<this._lstHorarioEmpleado.size();i++){
                if(this._lstHorarioEmpleado.get(i).getIdHorario()==codigo){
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
		for(int i=0; i<_lstHorarioEmpleado.size(); i++) {
			System.out.println(_lstHorarioEmpleado.get(i));
		}
	}
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para buscar un visitante de la coleccion
	 * @param indice que ocupa en la coleccion
	 * @return el objeto cliente de la posicion ingresada de la coleccion
	 */
	public HorarioEmpleado getHorarioEmpleadoPorIndice(int indice) {
		return _lstHorarioEmpleado.get(indice);
	}
        
        public String[] getDataArraycboxHorario(){
            String[] array=new String[_lstHorarioEmpleado.size()];
            for(int i=0;i<_lstHorarioEmpleado.size();i++){
                array[i]=_lstHorarioEmpleado.get(i).getNombreHorario(); 
            }
            return array;
        }
        
        
        
        
        
        
        public Object[][] getDataArray(){
            Object[][] array=new Object[_lstHorarioEmpleado.size()][5];
            for(int i=0;i<_lstHorarioEmpleado.size();i++){
                array[i][0]=_lstHorarioEmpleado.get(i).getIdHorario();
                array[i][1]=_lstHorarioEmpleado.get(i).getNombreHorario();
                array[i][2]=_lstHorarioEmpleado.get(i).getDiaSemana();
                array[i][3]=AdminFechas.timeToString(_lstHorarioEmpleado.get(i).getHorarioInicio());
                array[i][4]=AdminFechas.timeToString(_lstHorarioEmpleado.get(i).getHoraFin());
             }
            return array;
        }
    
        public String getInfoReporteCSV(){
            String resultado="ID Horario ; Nombre Horario ; Dia(s) Semana ; Hora de Inicio ; Hora Final ;\n";
            for (int i=0; i<_lstHorarioEmpleado.size(); i++){
                resultado +=_lstHorarioEmpleado.get(i).getIdHorario()+";"+   
                        _lstHorarioEmpleado.get(i).getNombreHorario()+";"+
                        _lstHorarioEmpleado.get(i).getDiaSemana()+";"+
                        _lstHorarioEmpleado.get(i).getHorarioInicio()+";"+
                        _lstHorarioEmpleado.get(i).getHoraFin()+";"+
                        "\n";
            }
            return resultado;
        }
        
        public void generarReportePDF() {
        String[] headers = {"ID Horario", "Nombre Horario", "Dia(s) Semana", "Hora de Inicio", "Hora Final"};
        Object[][] data = new Object[_lstHorarioEmpleado.size()][headers.length];
        int i = 0;
        for (HorarioEmpleado hEmp : _lstHorarioEmpleado) {
            data[i][0] = hEmp.getIdHorario();
            data[i][1] = hEmp.getNombreHorario();
            data[i][2] = hEmp.getDiaSemana();
            data[i][3] = AdminFechas.timeToString(hEmp.getHorarioInicio());
            data[i][4] = AdminFechas.timeToString(hEmp.getHoraFin());
            i++;
        }
        AdminPDF adminPDF = new AdminPDF();
        adminPDF.setNombreArchivo("Reporte de Horarios de Empleados");
        adminPDF.exportarPDF(headers, data, "Reporte de Horarios de Empleados");
    }
        
        public String getInfoReporteTXT(){
            String _resultado="ID Horario \t |   Nombre Horario \t |  Dia(s) Semana \t|  Hora de Inicio \t|  Hora Final \t| \n";
            for(int i=0; i<_lstHorarioEmpleado.size(); i++) {
                _resultado+="__________________________________________________________________________________________________________________\n";
		_resultado +=_lstHorarioEmpleado.get(i).getIdHorario()+"\t |"+
                            _lstHorarioEmpleado.get(i).getNombreHorario()+"\t |" +
                            _lstHorarioEmpleado.get(i).getDiaSemana()+"\t |" + 
                            AdminFechas.timeToString(_lstHorarioEmpleado.get(i).getHorarioInicio())+"\t |" +
                            AdminFechas.timeToString(_lstHorarioEmpleado.get(i).getHoraFin())+ "\n";
            }
            return _resultado;
        }
}
