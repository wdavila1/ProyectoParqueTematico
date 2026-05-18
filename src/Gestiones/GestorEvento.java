package Gestiones;

import java.util.LinkedList;

import Clases.Evento;
import Util.AdminFechas;
import Util.AdminPDF;
import java.io.Serializable;

public class GestorEvento implements Serializable{
	
	//Atributo
	private LinkedList<Evento> _lstEvento=new LinkedList<>();

	//Constructores
	 
	 public GestorEvento() {
			super();
		}

	public GestorEvento(LinkedList<Evento> _lstEvento) {
		super();
		this._lstEvento = _lstEvento;
	}
	 
	 //Get y Set
	
	public LinkedList<Evento> get_lstEvento() {
		return _lstEvento;
	}

	public void set_lstEvento(LinkedList<Evento> _lstEvento) {
		this._lstEvento = _lstEvento;
	}
	
	//CRUD
	
	/**
	 * Descripcion del metodo: Método para el registro de elementos a la lista
	 * @author Adriel Vivas, Wilson Avila
     * @param Even
     * @return true;
	 * @since 22Febrero2023
	 */
	
	public boolean AgregarEvento(Evento Even) {
		this._lstEvento.add(Even);
		return true;
	}
	
	/**
	 * Descripcion del metodo: Método utilizado para eliminar elementos de la ista
	 * @author Adriel Vivas, Wilson Avila
     * @param indice
     * @return 
	 * @since 22Febrero2023
	 */

    public boolean Eliminar(int indice){
            this._lstEvento.remove(indice);
            return true;
        }
    
    /**
     * Descripcion del metodo: Método utilizado para actualizar elementos de la ista
     * @author Adriel Vivas, Wilson Avila
     * @param evenModificado
     * @param posicion
     * @return 
     * @since 22Febrero2023
     */

    public boolean ModificarEvento(Evento evenModificado, int posicion) {
		this._lstEvento.set(posicion, evenModificado);
		return true;
	}
    
    /**
     * Descripcion del metodo: Método utilizado para buscar elementos en la lista
     * @author Adriel Vivas, Wilson Avila
     * @param codigoEvento
     * @return eventoEncontrado;
     * @since 22Febrero2023
     */

    public Evento buscarPorCodigo(int codigoEvento){
            Evento eventoEncontrado=null;
            for(int i=0;i<this._lstEvento.size();i++){
                if(this._lstEvento.get(i).getIdEvento()==codigoEvento){
                    eventoEncontrado=this._lstEvento.get(i);
                    break;
                }
            }
            return eventoEncontrado;
        }
	
    /**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para imprimir la coleccion en la consola
	 */
	public void imprimirTodos() {
		for(int i=0; i<_lstEvento.size(); i++) {
			System.out.println(_lstEvento.get(i));
		}
	}
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para buscar un visitante de la coleccion
	 * @param indice que ocupa en la coleccion
	 * @return el objeto cliente de la posicion ingresada de la coleccion
	 */
	public Evento getEventoPorIndice(int indice) {
		return _lstEvento.get(indice);
	}
        
        public int getIndicePorCodigo(int codigo){
            int indice=-1;
            for(int i=0;i<this._lstEvento.size();i++){
                if(this._lstEvento.get(i).getIdEvento()==codigo){
                    indice=i;
                    break;
                }
            }
            return indice;
        }
        
        public Object[][] getDataArray(){
            Object[][] array=new Object[_lstEvento.size()][5];
            for(int i=0;i<_lstEvento.size();i++){
                array[i][0]=_lstEvento.get(i).getIdEvento();
                array[i][1]=_lstEvento.get(i).getNombreEvento();
                array[i][2]=AdminFechas.DateToString(_lstEvento.get(i).getFechaEvento());
                array[i][3]=AdminFechas.timeToString(_lstEvento.get(i).getDuracionEvento());
                array[i][4]=_lstEvento.get(i).getDescripcion();
            }
            return array;
        }
    
        
    
        public String getInfoReporteCSV(){
            String resultado="ID Evento ; Nombre Evento ; Fecha Evento ; Duracion ; Descripcion ;\n";
            for (int i=0; i<_lstEvento.size(); i++){
                resultado +=_lstEvento.get(i).getIdEvento()+";"+   
                        _lstEvento.get(i).getNombreEvento()+";"+
                        _lstEvento.get(i).getFechaEvento()+";"+
                        _lstEvento.get(i).getDuracionEvento()+";"+
                        _lstEvento.get(i).getDescripcion()+";"+
                        "\n";
            }
            return resultado;
        }
        
            public void generarReportePDF() {
        String[] headers = {"ID Evento", "Nombre Evento", "Fecha Evento", "Duracion",  "Descripcion"};
        Object[][] data = new Object[_lstEvento.size()][headers.length];
        int i = 0;
        for (Evento evento : _lstEvento) {
            data[i][0] = evento.getIdEvento();
            data[i][1] = evento.getNombreEvento();
            data[i][2] = AdminFechas.DateToString(evento.getFechaEvento());
            data[i][3] = AdminFechas.timeToString(evento.getDuracionEvento());
            data[i][4] = evento.getDescripcion();
            i++;
        }
        AdminPDF adminPDF = new AdminPDF();
        adminPDF.setNombreArchivo("Reporte Eventos");
        adminPDF.exportarPDF(headers, data, "Reporte de los Eventos del parque");
    }
        
        
        public String getInfoReporteTXT(){
            String _resultado="ID Evento \t |   Nombre Evento \t |  Fecha Evento \t|  Duracion \t|  Descripcion \t|\n";
            for(int i=0; i<_lstEvento.size(); i++) {
                _resultado+="__________________________________________________________________________________________________________________\n";
		_resultado +=_lstEvento.get(i).getIdEvento()+"\t |"+
                            _lstEvento.get(i).getNombreEvento()+"\t |" +
                            AdminFechas.DateToString(_lstEvento.get(i).getFechaEvento())+"\t |" +
                            AdminFechas.timeToString(_lstEvento.get(i).getDuracionEvento())+"\t |" +
                            _lstEvento.get(i).getDescripcion()+"\n";
            }
            return _resultado;
        }
    
	 
}
