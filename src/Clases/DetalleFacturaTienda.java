package Clases;

import java.io.Serializable;

public class DetalleFacturaTienda implements Serializable{
    private ProductoTienda _producto;
    private double _cantidad;
    private double _subTotal;
    private double _IVA;


	
    public DetalleFacturaTienda() {
		super();
	}

    public DetalleFacturaTienda(ProductoTienda _producto, double _cantidad, double _subTotal, double _IVA) {
        this._producto = _producto;
        this._cantidad = _cantidad;
        this._subTotal = _subTotal;
        this._IVA = _IVA;
    }

    public ProductoTienda getProducto() {
        return _producto;
    }

    public void setProducto(ProductoTienda _producto) {
        this._producto = _producto;
    }

    public double getCantidad() {
        return _cantidad;
    }

    public void setCantidad(double _cantidad) {
        this._cantidad = _cantidad;
    }

    public double getSubTotal() {
        return _subTotal;
    }

    public void setSubTotal(double _subTotal) {
        this._subTotal = _subTotal;
    }

    public double getIVA() {
        return _IVA;
    }

    public void setIVA(double _IVA) {
        this._IVA = _IVA;
    }

    @Override
    public String toString() {
        return "DetalleFacturaTienda{" + "_producto=" + _producto + ", _cantidad=" + _cantidad + ", _subTotal=" + _subTotal + ", _IVA=" + _IVA + '}';
    }

	
    
}
