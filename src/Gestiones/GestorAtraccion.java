package Gestiones;

import java.util.LinkedList;

import Clases.Atraccion;
import Util.AdminFechas;
import Util.AdminPDF;
import java.io.Serializable;

public class GestorAtraccion implements Serializable {
	
	//Atributos
	private LinkedList<Atraccion> _lstAtraccion = new LinkedList<>();

	
	//Constructores
	

	public GestorAtraccion() {
		super();
	}


	public GestorAtraccion(LinkedList<Atraccion> _lstAtraccion) {
		super();
		this._lstAtraccion = _lstAtraccion;
	}

	
	//Get y Set
	
	public LinkedList<Atraccion> get_lstAtraccion() {
		return _lstAtraccion;
	}


	public void set_lstAtraccion(LinkedList<Atraccion> _lstAtraccion) {
		this._lstAtraccion = _lstAtraccion;
	}
	
	//CRUD
	
	
	/**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para agregar un empleado a la coleccion
	 * @param atr a agregar
	 * @return true si se agrego correctamente y false si no
	 */
	public boolean Agregar(Atraccion atr) {
		this._lstAtraccion.add(atr);
		return true;
	}
	
	/**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para eliminar un empleado de la coleccion
	 * @param indice del empleado a eliminar
	 * @return true si se elimino correctamente y false si no
	 */
	public boolean Eliminar(int indice){
            this._lstAtraccion.remove(indice);
            return true;
        }
    
    /**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para modificar un empleado de la coleccion
	 * @param posicion del empleado en la coleccion
	 * @param atrModificar se modificara en la coleccion
	 * @return true si se modifico correctamente y false si no
	 */
	public boolean Modificar(Atraccion atrModificar, int posicion) {
		this._lstAtraccion.set(posicion, atrModificar);
		return true;
	}
    
    /**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para buscar un empleado en la coleccion
	 * @param codigoAtraccion del empleado que se esta buscando
	 * @return "-1" si no se encontro el empleado y la posicion en la coleccion si se encontro
	 */
	public Atraccion buscarPorCodigo(int codigoAtraccion){
            Atraccion atraccionEncontrado=null;
            for(int i=0;i<this._lstAtraccion.size();i++){
                if(this._lstAtraccion.get(i).getIdAtraccion()==codigoAtraccion){
                    atraccionEncontrado=this._lstAtraccion.get(i);
                    break;
                }
            }
            return atraccionEncontrado;
        }

    public LinkedList<Atraccion> obtenerTodasLasAtracciones() {
        return _lstAtraccion;
    }
    
    /**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para imprimir la coleccion en la consola
	 */
	public void imprimirTodos() {
		for(int i=0; i<_lstAtraccion.size(); i++) {
			System.out.println(_lstAtraccion.get(i));
		}
	}
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para buscar un visitante de la coleccion
	 * @param indice que ocupa en la coleccion
	 * @return el objeto cliente de la posicion ingresada de la coleccion
	 */
	public Atraccion getAtraccionPorIndice(int indice) {
		return _lstAtraccion.get(indice);
	}
    
        public Object[][] getDataArray(){
            Object[][] array=new Object[_lstAtraccion.size()][6];
            for(int i=0;i<_lstAtraccion.size();i++){
                array[i][0]=_lstAtraccion.get(i).getIdAtraccion();
                array[i][1]=_lstAtraccion.get(i).getNombreAtraccion();
                array[i][2]=AdminFechas.timeToString(_lstAtraccion.get(i).getTiempoDuraciónAtraccion());
                array[i][3]=_lstAtraccion.get(i).getCapaciMaxPersonas();
                array[i][4]= _lstAtraccion.get(i).getTipoAtraccion().getNombreTipoAtraccion();
                array[i][5]= _lstAtraccion.get(i).getHorarioAtraccion().getNombreHorario();
            }
            return array;
        }
        
        
        public String getInfoReporteCSV(){
            String resultado="ID Atraccion ; Nombre Atraccion ; Duracion ; Cap. Personas ; Tipo Atraccion ; Horario ;\n";
            for (int i=0; i<_lstAtraccion.size(); i++){
                resultado +=_lstAtraccion.get(i).getIdAtraccion()+";"+   
                        _lstAtraccion.get(i).getNombreAtraccion()+";"+
                        _lstAtraccion.get(i).getTiempoDuraciónAtraccion()+";"+
                        _lstAtraccion.get(i).getCapaciMaxPersonas()+";"+
                        _lstAtraccion.get(i).getTipoAtraccion().getNombreTipoAtraccion()+";"+
                        _lstAtraccion.get(i).getHorarioAtraccion().getNombreHorario()+";"+
                        "\n";
            }
            return resultado;
        }
        
        public void generarReportePDF() {
            String[] headers = {"ID Atraccion", "Nombre Atraccion", "Duracion", "Cap. Personas", "Tipo Atraccion", "Horario"};
            Object[][] data = new Object[_lstAtraccion.size()][headers.length];
            int i = 0;
            for (Atraccion atraccion : _lstAtraccion) {
                data[i][0] = atraccion.getIdAtraccion();
                data[i][1] = atraccion.getNombreAtraccion();
                data[i][2] = AdminFechas.timeToString(atraccion.getTiempoDuraciónAtraccion());
                data[i][3] = atraccion.getCapaciMaxPersonas();
                data[i][4] = atraccion.getTipoAtraccion().getNombreTipoAtraccion();
                data[i][5] = atraccion.getHorarioAtraccion().getNombreHorario();
                i++;
            }
            AdminPDF adminPDF = new AdminPDF();
            adminPDF.setNombreArchivo("Reporte Atracciones");
            adminPDF.exportarPDF(headers, data, "Reporte de Atracciones");
        }
        
        public String getInfoReporteTXT(){
            String _resultado="ID Atraccion \t |   Nombre Atraccion \t |  Duracion \t|  Cap. Personas \t|  Tipo Atraccion \t|  Horario \t| \n";
            for(int i=0; i<_lstAtraccion.size(); i++) {
                _resultado+="________________________________________________________________________________________________________________________________________________________________________\n";
		_resultado +=_lstAtraccion.get(i).getIdAtraccion()+"\t |"+
                            _lstAtraccion.get(i).getNombreAtraccion()+"\t |" +
                            AdminFechas.timeToString(_lstAtraccion.get(i).getTiempoDuraciónAtraccion())+"\t |" + 
                            _lstAtraccion.get(i).getCapaciMaxPersonas()+"\t |" + 
                            
                             _lstAtraccion.get(i).getTipoAtraccion().getNombreTipoAtraccion()+ "\t |" +
                             _lstAtraccion.get(i).getHorarioAtraccion().getNombreHorario()+ "\t |" + "\n";
                 }
            return _resultado;
        }
    
    
}
