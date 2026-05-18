package Clases;

import java.io.Serializable;

public class ProductoTienda implements Serializable {
	private int _idProducto;
	private String _nombre;
	private double _precioVenta;
        private String _descripcionProducto;
	
	public ProductoTienda() {
		super();
	}

    public ProductoTienda(int _idProducto, String _nombre, double _precioVenta, String _descripcionProducto) {
        this._idProducto = _idProducto;
        this._nombre = _nombre;
        this._precioVenta = _precioVenta;
        this._descripcionProducto = _descripcionProducto;
    }

    public int getIdProducto() {
        return _idProducto;
    }

    public void setIdProducto(int _idProducto) {
        this._idProducto = _idProducto;
    }

    public String getNombre() {
        return _nombre;
    }

    public void setNombre(String _nombre) {
        this._nombre = _nombre;
    }

    public double getPrecioVenta() {
        return _precioVenta;
    }

    public void setPrecioVenta(double _precioVenta) {
        this._precioVenta = _precioVenta;
    }

    public String getDescripcionProducto() {
        return _descripcionProducto;
    }

    public void setDescripcionProducto(String _descripcionProducto) {
        this._descripcionProducto = _descripcionProducto;
    }

    @Override
    public String toString() {
        return "ProductoTienda{" + "_idProducto=" + _idProducto + ", _nombre=" + _nombre + ", _precioVenta=" + _precioVenta + ", _descripcionProducto=" + _descripcionProducto + '}';
    }
	
}
