package Clases;

import java.io.Serializable;

public class DetalleFacturaBoleto implements Serializable{
    private Boleto _boleto;
    private double _cantidad;
    private double _subTotal;
    private double _IVA;


	
    public DetalleFacturaBoleto() {
		super();
	}

    public DetalleFacturaBoleto(Boleto _boleto, double _cantidad, double _subTotal, double _IVA) {
        this._boleto = _boleto;
        this._cantidad = _cantidad;
        this._subTotal = _subTotal;
        this._IVA = _IVA;
    }

    public Boleto getBoleto() {
        return _boleto;
    }

    public void setBoleto(Boleto _boleto) {
        this._boleto = _boleto;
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
        return "DetalleFacturaTienda{" + "_boleto=" + _boleto + ", _cantidad=" + _cantidad + ", _subTotal=" + _subTotal + ", _IVA=" + _IVA + '}';
    }

	
    
}
