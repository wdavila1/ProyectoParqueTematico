package Gestiones;

import java.util.LinkedList;

import Clases.Tienda;
import Util.AdminFechas;
import Util.AdminPDF;
import java.io.Serializable;

public class GestorTienda implements Serializable{
	  
	//Atributo
	private LinkedList<Tienda> _lstTienda = new LinkedList<>();

	//Constructores
	
	public GestorTienda() {
		super();
	}
	
	public GestorTienda(LinkedList<Tienda> _lstTienda) {
		super();
	this._lstTienda = _lstTienda;
	}

	//Get y Set

    public LinkedList<Tienda> getLstTienda() {
        return _lstTienda;
    }

    public void setLstTienda(LinkedList<Tienda> _lstTienda) {
        this._lstTienda = _lstTienda;
    }
	
	
	
	//CRUD

	 	/**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para agregar una tienda a la coleccion
	 * @param tie a agregar
	 * @return true si se agrego correctamente y false si no
	 */
	public boolean Agregar(Tienda tie) {
		this._lstTienda.add(tie);
		return true;
	}
	    
	    
		 /**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para eliminar una tienda de la coleccion
	 * @param indice del empleado a eliminar
	 * @return true si se elimino correctamente y false si no
	 */
	public boolean Eliminar(int indice){
            this._lstTienda.remove(indice);
            return true;
        }
		
		/**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para modificar una tienda de la coleccion
	 * @param posicion del empleado en la coleccion
	 * @param tienModificar se modificara en la coleccion
	 * @return true si se modifico correctamente y false si no
	 */
	public boolean Modificar(Tienda tienModificar, int posicion) {
		this._lstTienda.set(posicion, tienModificar);
		return true;
	}
	    
	    /**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para buscar una tienda en la coleccion
	 * @param codigoTienda del empleado que se esta buscando
	 * @return "-1" si no se encontro el empleado y la posicion en la coleccion si se encontro
	 */
	public Tienda buscarPorCodigo(int codigoTienda){
            Tienda tiendaEncontrado=null;
            for(int i=0;i<this._lstTienda.size();i++){
                if(this._lstTienda.get(i).getIdTiendad()==codigoTienda){
                    tiendaEncontrado=this._lstTienda.get(i);
                    break;
                }
            }
            return tiendaEncontrado;
        }
        
        /**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para imprimir la coleccion en la consola
	 */
	public void imprimirTodos() {
		for(int i=0; i<_lstTienda.size(); i++) {
			System.out.println(_lstTienda.get(i));
		}
	}
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para buscar una tienda de la coleccion
	 * @param indice que ocupa en la coleccion
	 * @return el objeto tienda de la posicion ingresada de la coleccion
	 */
	public Tienda getTiendaPorIndice(int indice) {
		return _lstTienda.get(indice);
	}
        
        public Object[][] getDataArray(){
            Object[][] array=new Object[_lstTienda.size()][4];
            for(int i=0;i<_lstTienda.size();i++){
                array[i][0]=_lstTienda.get(i).getIdTiendad();
                array[i][1]=_lstTienda.get(i).getNombreTienda();
                array[i][2]=AdminFechas.DateToString(_lstTienda.get(i).getFechaRegistroTienda());
                array[i][3]=_lstTienda.get(i).getDescripcionTienda();
            }
            return array;
        }
    
        public String getInfoReporteCSV(){
            String resultado="ID Tienda ; Nombre Tienda ; Fecha Registro ; Descripcion ;\n";
            for (int i=0; i<_lstTienda.size(); i++){
                resultado +=_lstTienda.get(i).getIdTiendad()+";"+   
                        _lstTienda.get(i).getNombreTienda()+";"+
                        _lstTienda.get(i).getFechaRegistroTienda()+";"+
                        _lstTienda.get(i).getDescripcionTienda()+";"+
                        "\n";
            }
            return resultado;
        }
        
        public void generarReportePDF() {
        String[] headers = {"ID Tienda", "Nombre Tienda", "Fecha Registro", "Descripcion"};
        Object[][] data = new Object[_lstTienda.size()][headers.length];
        int i = 0;
        for (Tienda tienda : _lstTienda) {
            data[i][0] = tienda.getIdTiendad();
            data[i][1] = tienda.getNombreTienda();
            data[i][2] = AdminFechas.DateToString(tienda.getFechaRegistroTienda());
            data[i][3] = tienda.getDescripcionTienda();
            i++;
        }
        AdminPDF adminPDF = new AdminPDF();
        adminPDF.setNombreArchivo("Reporte de Tiendas");
        adminPDF.exportarPDF(headers, data, "Reporte de las Tiendas");
    }
        
        public String getInfoReporteTXT(){
            String _resultado="ID Tienda \t |   Nombre Tienda \t |  Fecha Registro \t|  Descripcion \t|\n";
            for(int i=0; i<_lstTienda.size(); i++) {
                _resultado+="__________________________________________________________________________________________________________________\n";
		_resultado +=_lstTienda.get(i).getIdTiendad()+"\t |"+
                            _lstTienda.get(i).getNombreTienda()+"\t |" +
                            AdminFechas.DateToString(_lstTienda.get(i).getFechaRegistroTienda())+"\t |" +
                            _lstTienda.get(i).getDescripcionTienda()+"\n";
            }
            return _resultado;
        }
}
