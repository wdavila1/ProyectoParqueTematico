/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestiones;

import Clases.PuestoEmpleado;
import java.util.LinkedList;
import Util.AdminPDF;
import Util.AdminFechas;
import java.io.Serializable;


/**
 *
 * @author Wilson Daniel Avila
 */
public class GestorPuestoEmpleado implements Serializable {
    
        //Atributo
	private LinkedList<PuestoEmpleado> _lstPuestoEmpleado =new LinkedList<>();

        public GestorPuestoEmpleado() {
        }
        
        public GestorPuestoEmpleado(LinkedList<PuestoEmpleado> _lstPuestoEmpleado) {
		super();
		this._lstPuestoEmpleado = _lstPuestoEmpleado;
	}
        
        //"get" y "set"

    public LinkedList<PuestoEmpleado> getLstPuestoEmpleado() {
        return _lstPuestoEmpleado;
    }

    public void setLstPuestoEmpleado(LinkedList<PuestoEmpleado> _lstPuestoEmpleado) {
        this._lstPuestoEmpleado = _lstPuestoEmpleado;
    }
        
    //CRUD
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para agregar un puesto de empleado a la coleccion
	 * @param pues a agregar
	 * @return true si se agrego correctamente y false si no
	 */
        
        public boolean AgregarPuestoEmpleado(PuestoEmpleado pues) {
		this._lstPuestoEmpleado.add(pues);
		return true;
	}
	
	

	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para modificar un puesto de empleado de la coleccion
	 * @param posicion del cliente en la coleccion
	 * @param puesEmpleadoModificado se modificara en la coleccion
	 * @return true si se modifico correctamente y false si no
	 */
	public boolean Modificar(PuestoEmpleado puesEmpleadoModificado, int posicion) {
		this._lstPuestoEmpleado.set(posicion, puesEmpleadoModificado);
		return true;
	}
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para eliminar un puesto de empleado de la coleccion
	 * @param indice del visitante a eliminar
	 * @return true si se elimino correctamente y false si no
	 */
	public boolean Eliminar(int indice){
            this._lstPuestoEmpleado.remove(indice);
            return true;
        }
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para buscar un puesto de empleado en la coleccion
	 * @param codigoPuesEmpleado del visitante que se esta buscando
	 * @return "-1" si no se encontro el visitante y la posicion en la coleccion si se encontro
	 */
	 public PuestoEmpleado buscarPorCodigo(int codigoPuesEmpleado){
            PuestoEmpleado puestoEncontrado=null;
            for(int i=0;i<this._lstPuestoEmpleado.size();i++){
                if(this._lstPuestoEmpleado.get(i).getIdPuesto()==codigoPuesEmpleado){
                    puestoEncontrado=this._lstPuestoEmpleado.get(i);
                    break;
                }
            }
            return puestoEncontrado;
        }
         
         
         
         public int getIndicePorCodigo(int codigo){
            int indice=-1;
            for(int i=0;i<this._lstPuestoEmpleado.size();i++){
                if(this._lstPuestoEmpleado.get(i).getIdPuesto()==codigo){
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
		for(int i=0; i<_lstPuestoEmpleado.size(); i++) {
			System.out.println(_lstPuestoEmpleado.get(i));
		}
	}
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para buscar un puesto de empleado de la coleccion
	 * @param indice que ocupa en la coleccion
	 * @return el objeto cliente de la posicion ingresada de la coleccion
	 */
	public PuestoEmpleado getPuestoEmpleadoPorIndice(int indice) {
		return _lstPuestoEmpleado.get(indice);
	}
	
    
    
     
    
     
    public Object[][] getDataArray(){
            Object[][] array=new Object[_lstPuestoEmpleado.size()][5];
            for(int i=0;i<_lstPuestoEmpleado.size();i++){
                array[i][0]=_lstPuestoEmpleado.get(i).getIdPuesto();
                array[i][1]=_lstPuestoEmpleado.get(i).getNombrePuesto();
                array[i][2]=_lstPuestoEmpleado.get(i).getSalario();
                array[i][3]=_lstPuestoEmpleado.get(i).getTipoDeContrato();
                array[i][4]=AdminFechas.DateToString(_lstPuestoEmpleado.get(i).getFechaRegistro());    
            }
            return array;
        }
    
    public String[] getDataArraycboxPuesto(){
            String[] array=new String[_lstPuestoEmpleado.size()];
            for(int i=0;i<_lstPuestoEmpleado.size();i++){
                array[i]=_lstPuestoEmpleado.get(i).getNombrePuesto(); 
            }
            return array;
        }
    
    public String[] getDataArraycboxSalario(){
            
            String[] array=new String[_lstPuestoEmpleado.size()];
            for(int i=0;i<_lstPuestoEmpleado.size();i++){
                array[i]=Double.toString(_lstPuestoEmpleado.get(i).getSalario());
            }
            return array;
        }
        
    
        public String getInfoReporteCSV(){
            String resultado="ID Puesto ; Puesto ; Salario ; Tipo contrato; Fecha de Registro; \n";
            for (int i=0; i<_lstPuestoEmpleado.size(); i++){
                resultado +=_lstPuestoEmpleado.get(i).getIdPuesto()+";"+   
                        _lstPuestoEmpleado.get(i).getNombrePuesto()+";"+
                        _lstPuestoEmpleado.get(i).getSalario()+";"+
                        _lstPuestoEmpleado.get(i).getTipoDeContrato()+";"+
                        _lstPuestoEmpleado.get(i).getFechaRegistro()+";"+
                        "\n";
            }
            return resultado;
        }
        
        public void generarReportePDF() {
    String[] headers = {"ID", "Puesto", "Salario", "Tipo contrato", "Fecha de Registro"};
    Object[][] data = new Object[_lstPuestoEmpleado.size()][headers.length];
    int i = 0;
    for (PuestoEmpleado visitante : _lstPuestoEmpleado) {
        data[i][0] = visitante.getIdPuesto();
        data[i][1] = visitante.getNombrePuesto();
        data[i][2] = visitante.getSalario();
        data[i][3] = visitante.getTipoDeContrato();
        data[i][4] = AdminFechas.DateToString(visitante.getFechaRegistro());
        i++;
    }
    AdminPDF adminPDF = new AdminPDF();
    adminPDF.setNombreArchivo("Reporte de Puestos de Empleado");
    adminPDF.exportarPDF(headers, data, "Reporte de Puestos de Empleado");
}
        
        
        public String getInfoReporteTXT(){
            String _resultado="ID Puesto \t |   Puesto \t |  Salario \t|  Tipo contrato \t|  Fecha de registro \t|\n";
            for(int i=0; i<_lstPuestoEmpleado.size(); i++) {
                _resultado+="__________________________________________________________________________________________________________________\n";
		_resultado +=_lstPuestoEmpleado.get(i).getIdPuesto()+"\t |"+
                            _lstPuestoEmpleado.get(i).getNombrePuesto()+"\t |" +
                            _lstPuestoEmpleado.get(i).getSalario()+"\t |" + 
                            _lstPuestoEmpleado.get(i).getTipoDeContrato()+"\t |" + 
                             AdminFechas.DateToString(_lstPuestoEmpleado.get(i).getFechaRegistro())+ "\n";
            }
            return _resultado;
        }
        
        
        
}
