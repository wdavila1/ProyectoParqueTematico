package Gestiones;

import java.util.LinkedList;

import Clases.FormaPago;
import Util.AdminFechas;
import Util.AdminPDF;
import java.io.Serializable;

public class GestorFormaPago implements Serializable{
	
	//Atributos
	private LinkedList<FormaPago> _lstFormaPago = new LinkedList<>();

	//Constructores

	public GestorFormaPago() {
		super();
	}
	
	//Get y Set
	
	public LinkedList<FormaPago> get_lstFormaPago() {
		return _lstFormaPago;
	}

	public void set_lstFormaPago(LinkedList<FormaPago> _lstFormaPago) {
		this._lstFormaPago = _lstFormaPago;
	}
	
	
	/**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para agregar una forma de pago a la coleccion
	 * @param fPago a agregar
	 * @return true si se agrego correctamente y false si no
	 */
	public boolean AgregarFormaPago(FormaPago fPago) {
		this._lstFormaPago.add(fPago);
		return true;
	}
	
	/**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para modificar una forma de pago de la coleccion
	 * @param posicion de la forma de pago en la coleccion
	 * @param fPagoModificado se modificara en la coleccion
	 * @return true si se modifico correctamente y false si no
	 */
	public boolean ModificarFormaPago(FormaPago fPagoModificado, int posicion) {
		this._lstFormaPago.set(posicion, fPagoModificado);
		return true;
	}
	
	/**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para eliminar una forma de pago de la coleccion
	 * @param indice de la forma de pago a eliminar
	 * @return true si se elimino correctamente y false si no
	 */
	public boolean Eliminar(int indice){
            this._lstFormaPago.remove(indice);
            return true;
        }
	
	/**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para buscar una forma de pago en la coleccion
	 * @param codigoFormaPago de la forma de pago que se esta buscando
	 * @return "-1" si no se encontro la forma de pago y la posicion en la coleccion si se encontro
	 */
	public FormaPago buscarPorCodigo(int codigoFormaPago){
            FormaPago formaPagoEncontrado=null;
            for(int i=0;i<this._lstFormaPago.size();i++){
                if(this._lstFormaPago.get(i).getCodigoFormaPago()==codigoFormaPago){
                    formaPagoEncontrado=this._lstFormaPago.get(i);
                    break;
                }
            }
            return formaPagoEncontrado;
        }
	
	/**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para imprimir la coleccion en la consola
	 */
	public void imprimirTodos() {
		for(int i=0; i<_lstFormaPago.size(); i++) {
			System.out.println(_lstFormaPago.get(i));
		}
	}
	
	/**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para buscar una forma de pago de la coleccion
	 * @param indice que ocupa en la coleccion
	 * @return el objeto FormaPago de la posicion ingresada
	 */
	public FormaPago getFormaPagoPorIndice(int indice) {
		return _lstFormaPago.get(indice);
	}
        
        public int getIndicePorCodigo(int codigo){
            int indice=-1;
            for(int i=0;i<this._lstFormaPago.size();i++){
                if(this._lstFormaPago.get(i).getCodigoFormaPago()==codigo){
                    indice=i;
                    break;
                }
            }
            return indice;
        }
        
        public String[] getDataArraycboxFormaPago(){
            
            String[] array=new String[_lstFormaPago.size()];
            for(int i=0;i<_lstFormaPago.size();i++){
                array[i]=_lstFormaPago.get(i).getTipoPago(); 
            }
            return array;
        }
        
        public Object[][] getDataArray(){
            Object[][] array=new Object[_lstFormaPago.size()][4];
            for(int i=0;i<_lstFormaPago.size();i++){
                array[i][0]=_lstFormaPago.get(i).getCodigoFormaPago();
                array[i][1]=_lstFormaPago.get(i).getTipoPago();
                array[i][2]=AdminFechas.DateToString(_lstFormaPago.get(i).getFechaRegistro());
                array[i][3]=_lstFormaPago.get(i).getDescripcion();
            }
            return array;
        }
	
        public String getInfoReporteCSV(){
            String resultado="ID Forma Pago; Forma Pago ; Fecha Registro ; Descripcion ;\n";
            for (int i=0; i<_lstFormaPago.size(); i++){
                resultado +=_lstFormaPago.get(i).getCodigoFormaPago()+";"+   
                        _lstFormaPago.get(i).getTipoPago()+";"+
                        _lstFormaPago.get(i).getFechaRegistro()+";"+
                        _lstFormaPago.get(i).getDescripcion()+";"+
                        "\n";
            }
            return resultado;
        }
        
            public void generarReportePDF() {
        String[] headers = {"ID Forma Pago", "Forma Pago", "Fecha Registro", "Descripcion"};
        Object[][] data = new Object[_lstFormaPago.size()][headers.length];
        int i = 0;
        for (FormaPago formaPago : _lstFormaPago) {
            data[i][0] = formaPago.getCodigoFormaPago();
            data[i][1] = formaPago.getTipoPago();
            data[i][2] = AdminFechas.DateToString(formaPago.getFechaRegistro());
            data[i][3] = formaPago.getDescripcion();
            i++;
        }
        AdminPDF adminPDF = new AdminPDF();
        adminPDF.setNombreArchivo("Reporte Formas Pago");
        adminPDF.exportarPDF(headers, data, "Reporte de Formas de pago");
    }

       public String getInfoReporteTXT(){
            String _resultado="ID Forma Pago \t |   Forma Pago \t |  Fecha Registro \t|  Descripcion \t|\n";
            for(int i=0; i<_lstFormaPago.size(); i++) {
                _resultado+="__________________________________________________________________________________________________________________\n";
		_resultado +=_lstFormaPago.get(i).getCodigoFormaPago()+"\t |"+
                            _lstFormaPago.get(i).getTipoPago()+"\t |" +
                            AdminFechas.DateToString(_lstFormaPago.get(i).getFechaRegistro())+"\t |" +
                            _lstFormaPago.get(i).getDescripcion()+"\n";
            }
            return _resultado;
        }
       
       public FormaPago obtenerFormaPago(int codigoFormaPago) {
		FormaPago formaPagoEncontrado=null;
		for(int i=0;i<_lstFormaPago.size(); i++) {
			if(_lstFormaPago.get(i).getCodigoFormaPago()==codigoFormaPago) {
				formaPagoEncontrado=_lstFormaPago.get(i);
				break;
			}
			
		}
		return formaPagoEncontrado;
	}

}
