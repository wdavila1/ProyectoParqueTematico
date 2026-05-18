package Gestiones;

import java.util.LinkedList;

import Clases.Visitante;
import Util.AdminFechas;
import Util.AdminPDF;
import java.io.Serializable;

public class GestorVisitante implements Serializable {
	
	//Atributo
	private LinkedList<Visitante> _lstVisitantes=new LinkedList<>();

	//Constructores

	public GestorVisitante() {
		super();
	}
	
	public GestorVisitante(LinkedList<Visitante> _lstVisitantes) {
		super();
		this._lstVisitantes = _lstVisitantes;
	}



	//"get" y "set"
	public LinkedList<Visitante> get_lstVisitantes() {
		return _lstVisitantes;
	}

	public void set_lstVisitantes(LinkedList<Visitante> _lstVisitantes) {
		this._lstVisitantes = _lstVisitantes;
	}
	
	//CRUD
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para agregar un Visitante a la coleccion
	 * @param vis a agregar
	 * @return true si se agrego correctamente y false si no
	 */
        
        public boolean AgregarVisitante(Visitante vis) {
		this._lstVisitantes.add(vis);
		return true;
	}
	
	

	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para modificar un visitante de la coleccion
	 * @param posicion del cliente en la coleccion
	 * @param visModificado se modificara en la coleccion
	 * @return true si se modifico correctamente y false si no
	 */
	public boolean ModificarVisitante(Visitante visModificado, int posicion) {
		this._lstVisitantes.set(posicion, visModificado);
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
            this._lstVisitantes.remove(indice);
            return true;
        }
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para buscar un visitante en la coleccion
	 * @param codigoVisitante del visitante que se esta buscando
	 * @return "-1" si no se encontro el visitante y la posicion en la coleccion si se encontro
	 */
	 public Visitante buscarPorCodigo(int codigoVisitante){
            Visitante visitanteEncontrado=null;
            for(int i=0;i<this._lstVisitantes.size();i++){
                if(this._lstVisitantes.get(i).get_id()==codigoVisitante){
                    visitanteEncontrado=this._lstVisitantes.get(i);
                    break;
                }
            }
            return visitanteEncontrado;
        }
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para imprimir la coleccion en la consola
	 */
	public void imprimirTodos() {
		for(int i=0; i<_lstVisitantes.size(); i++) {
			System.out.println(_lstVisitantes.get(i));
		}
	}
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para buscar un visitante de la coleccion
	 * @param indice que ocupa en la coleccion
	 * @return el objeto cliente de la posicion ingresada de la coleccion
	 */
	public Visitante getClientePorIndice(int indice) {
		return _lstVisitantes.get(indice);
	}
	
    
    
    public Object[][] getDataArray(){
            Object[][] array=new Object[_lstVisitantes.size()][8];
            for(int i=0;i<_lstVisitantes.size();i++){
                array[i][0]=_lstVisitantes.get(i).get_id();
                array[i][1]=_lstVisitantes.get(i).get_nombres();
                array[i][2]=_lstVisitantes.get(i).get_apellidos();
                array[i][3]=_lstVisitantes.get(i).get_edad();
                array[i][4]=_lstVisitantes.get(i).get_pesoVisitante();
                array[i][5]=_lstVisitantes.get(i).get_alturaVisitante();
                array[i][6]=AdminFechas.DateToString(_lstVisitantes.get(i).getFechaRegistro());
                array[i][7]= _lstVisitantes.get(i).getGenero();
                
            }
            return array;
        }
    
        
    
        public String getInfoReporteCSV(){
            String resultado="ID Visitante ; Nombres ; Apellidos ; Edad ; Peso ; Altura ; Fecha de Registro; Genero; \n";
            for (int i=0; i<_lstVisitantes.size(); i++){
                resultado +=_lstVisitantes.get(i).get_id()+";"+   
                        _lstVisitantes.get(i).get_nombres()+";"+
                        _lstVisitantes.get(i).get_apellidos()+";"+
                        _lstVisitantes.get(i).get_edad()+";"+
                        _lstVisitantes.get(i).get_pesoVisitante()+";"+
                        _lstVisitantes.get(i).get_alturaVisitante()+";"+
                        _lstVisitantes.get(i).getFechaRegistro()+";"+
                        _lstVisitantes.get(i).getGenero()+";"+
                        "\n";
            }
            return resultado;
        }
        
            public void generarReportePDF() {
        String[] headers = {"ID", "Nombres", "Apellidos", "Edad", "Peso", "Altura", "Fecha de registro", "Genero"};
        Object[][] data = new Object[_lstVisitantes.size()][headers.length];
        int i = 0;
        for (Visitante visitante : _lstVisitantes) {
            data[i][0] = visitante.get_id();
            data[i][1] = visitante.get_nombres();
            data[i][2] = visitante.get_apellidos();
            data[i][3] = visitante.get_edad();
            data[i][4] = visitante.get_pesoVisitante();
            data[i][5] = visitante.get_alturaVisitante();
            data[i][6] = AdminFechas.DateToString(visitante.getFechaRegistro());
            data[i][7] = visitante.getGenero();
            i++;
        }
        AdminPDF adminPDF = new AdminPDF();
        adminPDF.setNombreArchivo("Reporte Visitantes");
        adminPDF.exportarPDF(headers, data, "Reporte de Visitantes");
    }
        
        
        public String getInfoReporteTXT(){
            String _resultado="ID Visitante \t |   Nombres \t |  Apellidos \t|  Edad \t|  Peso \t|  Altura \t|  Fecha de registro \t|  Genero \t| \n";
            for(int i=0; i<_lstVisitantes.size(); i++) {
                _resultado+="__________________________________________________________________________________________________________________\n";
		_resultado +=_lstVisitantes.get(i).get_id()+"\t |"+
                            _lstVisitantes.get(i).get_nombres() +"\t |" +
                            _lstVisitantes.get(i).get_apellidos()+"\t |" + 
                            _lstVisitantes.get(i).get_edad()+"\t |" + 
                            _lstVisitantes.get(i).get_pesoVisitante()+"\t |" + 
                            _lstVisitantes.get(i).get_alturaVisitante()+"\t |" +
                             AdminFechas.DateToString(_lstVisitantes.get(i).getFechaRegistro())+"\t |" +
                             _lstVisitantes.get(i).getGenero()+ "\n";
            }
            return _resultado;
        }
        
        public Visitante obtenerVisitante(int codigoVisitante) {
		Visitante visitanteEncontrado=null;
		for(int i=0;i<_lstVisitantes.size(); i++) {
			if(_lstVisitantes.get(i).get_id()==codigoVisitante) {
				visitanteEncontrado=_lstVisitantes.get(i);
				break;
			}
			
		}
		return visitanteEncontrado;
	}
}
