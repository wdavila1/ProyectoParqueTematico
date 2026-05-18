package Gestiones;

import Clases.FacturaTienda;
import java.io.Serializable;
import java.util.LinkedList;


public class GestorFacturaTienda implements Serializable {
    private LinkedList<FacturaTienda> _lstFactura=new LinkedList<>();

    public GestorFacturaTienda() {
    }
    
    public boolean Agregar(FacturaTienda facturaTienda) {
		int nuevoCodigo=GenerarCodigoFactura();
		facturaTienda.setCodigo(nuevoCodigo);
		_lstFactura.add(facturaTienda);
		return true;
	}
        
        public boolean Modificar(FacturaTienda facturaTienda, int _posicion){
            _lstFactura.set(_posicion, facturaTienda);
            return true;
        }
        
        public boolean Eliminar(int indice){
            this._lstFactura.remove(indice);
            return true;
        }
        
	
	public int GenerarCodigoFactura() {
		return _lstFactura.size()+1;
	}
        
        
        public FacturaTienda getFacturaByIndex(int _indice){
            return this._lstFactura.get(_indice);
        }
        
        public FacturaTienda buscarFactura(int _codigoFactura) {
		FacturaTienda facturaEncontrado=null;
		for(int i=0;i<_lstFactura.size(); i++) {
			if(_lstFactura.get(i).getCodigo()==_codigoFactura) {
				facturaEncontrado=_lstFactura.get(i);
				break;
			}
		}
		return facturaEncontrado;
	}
        
         public int getPosicionFactura(int _codigoFactura) {
		int posicion=-1;
		for(int i=0;i<_lstFactura.size(); i++) {
			if(_lstFactura.get(i).getCodigo()==_codigoFactura) {
				posicion=i;
				break;
			}
		}
		return posicion;
	}
	
	public void imprimirTodos() {
		for(int i=0;i<_lstFactura.size(); i++) {
			System.out.println(_lstFactura.get(i));
			
		}
	}
        
        
         public Object[][] getArrayGestion() {
            Object [][] array=new Object[this._lstFactura.size()][6];
		for(int i=0; i<_lstFactura.size(); i++) {	
                    array[i][0]=   _lstFactura.get(i).getCodigo();
                    array[i][1]=   _lstFactura.get(i).getVisitante().get_nombres()+" "+_lstFactura.get(i).getVisitante().get_apellidos();
                    array[i][2]=   _lstFactura.get(i).getFecha();
                    array[i][3]=   Double.toString(_lstFactura.get(i).getTotalFactura());
                    array[i][4]=   _lstFactura.get(i).getFormaPago().getTipoPago();
		}
            return  array;   
	}
    
}
