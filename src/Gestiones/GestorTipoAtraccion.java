package Gestiones;

import Clases.TipoAtraccion;
import java.util.LinkedList;
import Util.AdminFechas;
import Util.AdminPDF;
import java.io.Serializable;

public class GestorTipoAtraccion implements Serializable {
	
	//Atributo
	private LinkedList<TipoAtraccion> _lstTipoAtraccion=new LinkedList<>();

	//Constructores

	public GestorTipoAtraccion() {
		super();
	}
	
	public GestorTipoAtraccion(LinkedList<TipoAtraccion> _lstTipoAtraccion) {
		super();
		this._lstTipoAtraccion = _lstTipoAtraccion;
	}



	//"get" y "set"

    public LinkedList<TipoAtraccion> getLstTipoAtraccion() {
        return _lstTipoAtraccion;
    }

    public void setLstTipoAtraccion(LinkedList<TipoAtraccion> _lstTipoAtraccion) {
        this._lstTipoAtraccion = _lstTipoAtraccion;
    }
	
        
	//CRUD
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para agregar un Visitante a la coleccion
	 * @param tAtr a agregar
	 * @return true si se agrego correctamente y false si no
	 */
        
        public boolean AgregarTipoAtraccion(TipoAtraccion tAtr) {
		this._lstTipoAtraccion.add(tAtr);
		return true;
	}
	
	

	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para modificar un visitante de la coleccion
	 * @param posicion del cliente en la coleccion
	 * @param tAtrModificado se modificara en la coleccion
	 * @return true si se modifico correctamente y false si no
	 */
	public boolean ModificarTipoAtraccion(TipoAtraccion tAtrModificado, int posicion) {
		this._lstTipoAtraccion.set(posicion, tAtrModificado);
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
            this._lstTipoAtraccion.remove(indice);
            return true;
        }
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para buscar un visitante en la coleccion
	 * @param codigoTipoAtraccion del visitante que se esta buscando
	 * @return "-1" si no se encontro el visitante y la posicion en la coleccion si se encontro
	 */
	 public TipoAtraccion buscarPorCodigo(int codigoTipoAtraccion){
            TipoAtraccion tipoAtraccionEncontrado=null;
            for(int i=0;i<this._lstTipoAtraccion.size();i++){
                if(this._lstTipoAtraccion.get(i).getIdTipoAtraccion()==codigoTipoAtraccion){
                    tipoAtraccionEncontrado=this._lstTipoAtraccion.get(i);
                    break;
                }
            }
            return tipoAtraccionEncontrado;
        }
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para imprimir la coleccion en la consola
	 */
	public void imprimirTodos() {
		for(int i=0; i<_lstTipoAtraccion.size(); i++) {
			System.out.println(_lstTipoAtraccion.get(i));
		}
	}
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para buscar un tipo de atraccion de la coleccion
	 * @param indice que ocupa en la coleccion
	 * @return el objeto cliente de la posicion ingresada de la coleccion
	 */
	public TipoAtraccion getTipoAtraccionPorIndice(int indice) {
		return _lstTipoAtraccion.get(indice);
	}
        
        public int getIndicePorCodigo(int codigo){
            int indice=-1;
            for(int i=0;i<this._lstTipoAtraccion.size();i++){
                if(this._lstTipoAtraccion.get(i).getIdTipoAtraccion()==codigo){
                    indice=i;
                    break;
                }
            }
            return indice;
        }
        
        public String[] getDataArraycboxTipoAtraccion(){
            
            String[] array=new String[_lstTipoAtraccion.size()];
            for(int i=0;i<_lstTipoAtraccion.size();i++){
                array[i]=_lstTipoAtraccion.get(i).getNombreTipoAtraccion(); 
            }
            return array;
        }
	
    
    
    public Object[][] getDataArray(){
            Object[][] array=new Object[_lstTipoAtraccion.size()][4];
            for(int i=0;i<_lstTipoAtraccion.size();i++){
                array[i][0]=_lstTipoAtraccion.get(i).getIdTipoAtraccion();
                array[i][1]=_lstTipoAtraccion.get(i).getNombreTipoAtraccion();
                array[i][2]=AdminFechas.DateToString(_lstTipoAtraccion.get(i).getFechaRegistro());
                array[i][3]=_lstTipoAtraccion.get(i).getDescripcionTipoAtraccion();
            }
            return array;
        }
    
        
    
        public String getInfoReporteCSV(){
            String resultado="ID Tipo Atraccion ; Nombre Tipo Atraccion ; Fecha Registro ; Descripcion ;\n";
            for (int i=0; i<_lstTipoAtraccion.size(); i++){
                resultado +=_lstTipoAtraccion.get(i).getIdTipoAtraccion()+";"+   
                        _lstTipoAtraccion.get(i).getNombreTipoAtraccion()+";"+
                        _lstTipoAtraccion.get(i).getFechaRegistro()+";"+
                        _lstTipoAtraccion.get(i).getDescripcionTipoAtraccion()+";"+
                        "\n";
            }
            return resultado;
        }
        
            public void generarReportePDF() {
        String[] headers = {"ID Tipo Atraccion", "Nombre T. Atraccion", "Fecha Registro", "Descripcion"};
        Object[][] data = new Object[_lstTipoAtraccion.size()][headers.length];
        int i = 0;
        for (TipoAtraccion tipoAtraccion : _lstTipoAtraccion) {
            data[i][0] = tipoAtraccion.getIdTipoAtraccion();
            data[i][1] = tipoAtraccion.getNombreTipoAtraccion();
            data[i][2] = AdminFechas.DateToString(tipoAtraccion.getFechaRegistro());
            data[i][3] = tipoAtraccion.getDescripcionTipoAtraccion();
            i++;
        }
        AdminPDF adminPDF = new AdminPDF();
        adminPDF.setNombreArchivo("Reporte de Tipos de Atraccion");
        adminPDF.exportarPDF(headers, data, "Reporte de Tipos de Atraccion");
    }
        
        
        public String getInfoReporteTXT(){
            String _resultado="ID Tipo Atraccion \t |   Nombre T. Atraccion \t |  Fecha Registro \t|  Descripcion \t|\n";
            for(int i=0; i<_lstTipoAtraccion.size(); i++) {
                _resultado+="__________________________________________________________________________________________________________________\n";
		_resultado +=_lstTipoAtraccion.get(i).getIdTipoAtraccion()+"\t |"+
                            _lstTipoAtraccion.get(i).getNombreTipoAtraccion()+"\t |" +
                            AdminFechas.DateToString(_lstTipoAtraccion.get(i).getFechaRegistro())+"\t |" +
                            _lstTipoAtraccion.get(i).getDescripcionTipoAtraccion()+"\n";
            }
            return _resultado;
        }
}
