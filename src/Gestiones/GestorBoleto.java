package Gestiones;

import java.util.LinkedList;
import Clases.Boleto;
import Util.AdminPDF;
import java.io.Serializable;

public class GestorBoleto implements Serializable {
	
	//Atributo
	private LinkedList<Boleto> _lstboleto=new LinkedList<>();

   //Constructores
	
	public GestorBoleto() {
		super();
	}
	
	//Get y Set
	
	 public LinkedList<Boleto> get_lstboleto() {
		return _lstboleto;
	}

	public void set_lstboleto(LinkedList<Boleto> _lstboleto) {
		this._lstboleto = _lstboleto;
	}
	

	//CRUD
	
	/**
	 * Descripcion del metodo: Método para el registro de elementos a la lista
	 * @author Adriel Vivas, Wilson Avila
	 * @since 22Febrero2023
	 */
	
        public boolean AgregarBoleto(Boleto bol) {
		this._lstboleto.add(bol);
		return true;
	}

    /**
     * Descripcion del metodo: Método utilizado para actualizar elementos de la ista
     * @author Adriel Vivas, Wilson Avila
     * @since 22Febrero2023
     */

	public boolean ModificarBoleto(Boleto bolModificado, int posicion) {
		this._lstboleto.set(posicion, bolModificado);
		return true;
	}

	/**
	 * Descripcion del metodo: Método utilizado para eliminar elementos de la ista
	 * @author Adriel Vivas, Wilson Avila
	 * @since 22Febrero2023
	 */
	
    public boolean Eliminar(int indice){
            this._lstboleto.remove(indice);
            return true;
        }

    
    /**
     * Descripcion del metodo: Método utilizado para buscar elementos en la lista
     * @author Adriel Vivas, Wilson Avila
     * @since 22Febrero2023
     */
    
    public Boleto buscarPorCodigo(int codigoBoleto){
            Boleto boletoEncontrado=null;
            for(int i=0;i<this._lstboleto.size();i++){
                if(this._lstboleto.get(i).getIdBoleto()==codigoBoleto){
                    boletoEncontrado=this._lstboleto.get(i);
                    break;
                }
            }
            return boletoEncontrado;
        }
    
        public Boleto getBoletoPorIndice(int indice) {
		return _lstboleto.get(indice);
	}
    
    /*
    public String[] getDataArrayString(){
            String[] array=new String[_lstboleto.size()];
            for(int i=0;i<_lstboleto.size();i++){
                array[i]=_lstboleto.get(i).getTipoDeBoleto(); 
            }
            return array;
        }
        */
        
        public Object[][] getDataArray(){
            Object[][] array=new Object[_lstboleto.size()][4];
            for(int i=0;i<_lstboleto.size();i++){
                array[i][0]=_lstboleto.get(i).getIdBoleto();
                array[i][1]=_lstboleto.get(i).getTipoDeBoleto();
                array[i][2]=_lstboleto.get(i).getPrecioBoleto();
                array[i][3]=_lstboleto.get(i).getDescripcionBoleto();
            }
            return array;
        }
        
        public String getInfoReporteCSV(){
            String resultado="ID Boleto ; Nombre Boleto ; Precio Boleto ; Descripcion ;\n";
            for (int i=0; i<_lstboleto.size(); i++){
                resultado +=_lstboleto.get(i).getIdBoleto()+";"+   
                        _lstboleto.get(i).getTipoDeBoleto()+";"+
                        _lstboleto.get(i).getPrecioBoleto()+";"+
                        _lstboleto.get(i).getDescripcionBoleto()+";"+
                        "\n";
            }
            return resultado;
        }
        
            public void generarReportePDF() {
        String[] headers = {"ID Boleto", "Nombre Boleto", "Precio Boleto", "Descripcion"};
        Object[][] data = new Object[_lstboleto.size()][headers.length];
        int i = 0;
        for (Boleto boleto : _lstboleto) {
            data[i][0] = boleto.getIdBoleto();
            data[i][1] = boleto.getTipoDeBoleto();
            data[i][2] = boleto.getPrecioBoleto();
            data[i][3] = boleto.getDescripcionBoleto();
            i++;
        }
        AdminPDF adminPDF = new AdminPDF();
        adminPDF.setNombreArchivo("Reporte Boletos");
        adminPDF.exportarPDF(headers, data, "Reporte de Boletos");
    }
        
        
        public String getInfoReporteTXT(){
            String _resultado="ID Boleto \t |   Nombre Boleto \t |  Precio Boleto \t|  Descripcion \t|\n";
            for(int i=0; i<_lstboleto.size(); i++) {
                _resultado+="__________________________________________________________________________________________________________________\n";
		_resultado +=_lstboleto.get(i).getIdBoleto()+"\t |"+
                            _lstboleto.get(i).getTipoDeBoleto()+"\t |" +
                            _lstboleto.get(i).getPrecioBoleto()+"\t |" + 
                            _lstboleto.get(i).getDescripcionBoleto()+ "\n";
            }
            return _resultado;
        }
        
        public Boleto obtenerBoleto(int codigoBoleto) {
		Boleto boletoEncontrado=null;
		for(int i=0;i<_lstboleto.size(); i++) {
			if(_lstboleto.get(i).getIdBoleto()==codigoBoleto) {
				boletoEncontrado=_lstboleto.get(i);
				break;
			}
			
		}
		return boletoEncontrado;
	}
        
        
        public Boleto obtenerBoleto(String _nombre) {
		Boleto boletoEncontrado=null;
		for(int i=0;i<_lstboleto.size(); i++) {
			if(_lstboleto.get(i).getTipoDeBoleto().toLowerCase().contains(_nombre.toLowerCase())){
				boletoEncontrado=_lstboleto.get(i);
				break;
			}
			
		}
		return boletoEncontrado;
	}
}
