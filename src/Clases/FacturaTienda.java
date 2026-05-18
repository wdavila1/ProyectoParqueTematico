package Clases;

import java.io.Serializable;
import java.util.Date;
import java.util.LinkedList;

public class FacturaTienda implements Serializable {
        private int _codigo;
	private String _fecha;
	private Visitante _visitante;
        private FormaPago _formaPago;
	private LinkedList<DetalleFacturaTienda> _detalleFactura=new LinkedList<>();
        private double _totalFactura;

    public FacturaTienda() {
    }

    public FacturaTienda(int _codigo, String _fecha, Visitante _visitante, FormaPago _formaPago, double _totalFactura) {
        this._codigo = _codigo;
        this._fecha = _fecha;
        this._visitante = _visitante;
        this._formaPago = _formaPago;
        this._totalFactura = _totalFactura;
    }

    

    public int getCodigo() {
        return _codigo;
    }

    public void setCodigo(int _codigo) {
        this._codigo = _codigo;
    }

    public String getFecha() {
        return _fecha;
    }

    public void setFecha(String _fecha) {
        this._fecha = _fecha;
    }

    public Visitante getVisitante() {
        return _visitante;
    }

    public void setVisitante(Visitante _visitante) {
        this._visitante = _visitante;
    }

    public LinkedList<DetalleFacturaTienda> getDetalleFactura() {
        return _detalleFactura;
    }

    public void setDetalleFactura(LinkedList<DetalleFacturaTienda> _detalleFactura) {
        this._detalleFactura = _detalleFactura;
    }

    
    public double getTotalFactura() {
        double _total=0;
        for(int i=0;i<_detalleFactura.size();i++){
            _total+=(_detalleFactura.get(i).getCantidad()*_detalleFactura.get(i).getProducto().getPrecioVenta())+((_detalleFactura.get(i).getCantidad()*_detalleFactura.get(i).getProducto().getPrecioVenta())*0.15);
        }
        return _total;
    }
    
    public void setTotalFactura(double _totalFactura) {
        this._totalFactura = _totalFactura;
    }

    public FormaPago getFormaPago() {
        return _formaPago;
    }

    public void setFormaPago(FormaPago _formaPago) {
        this._formaPago = _formaPago;
    }

    @Override
    public String toString() {
        return "FacturaTienda{" + "_codigo=" + _codigo + ", _fecha=" + _fecha + ", _visitante=" + _visitante + ", _formaPago=" + _formaPago + ", _detalleFactura=" + _detalleFactura + ", _totalFactura=" + _totalFactura + '}';
    }
    
    


    
        
        //-----------------------------------------------------------------------------------------------------------------------------
    
    /**
	 * Metodo para agregar detalle a mi factura
	 * @param detalle
	 * @return
	 */
    public boolean agregarDetalle(DetalleFacturaTienda detalle) {
		_detalleFactura.add(detalle);
		return true;
		
	}
    
    
    
    
    
    
    
    
    
  //---------------------------------------------------------------------------------------------------------------------------------------  
    
    public Object[][] getArrayDetalleFactura() {
            Object [][] array=new Object[this._detalleFactura.size()][6];
		for(int i=0; i<_detalleFactura.size(); i++) {	
                    array[i][0]=  Double.toString(_detalleFactura.get(i).getCantidad());
                    array[i][1]=  _detalleFactura.get(i).getProducto().getNombre();
                    array[i][2]=  Double.toString(_detalleFactura.get(i).getProducto().getPrecioVenta());
                    array[i][3]= Double.toString(_detalleFactura.get(i).getProducto().getPrecioVenta()*_detalleFactura.get(i).getCantidad());
                    array[i][4]= Double.toString((_detalleFactura.get(i).getProducto().getPrecioVenta()*_detalleFactura.get(i).getCantidad())*0.15);
		}
            return  array;   
	}
	
    
}
