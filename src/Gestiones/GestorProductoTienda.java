package Gestiones;

import java.util.LinkedList;

import Clases.ProductoTienda;
import Util.AdminPDF;
import java.io.Serializable;

public class GestorProductoTienda implements Serializable {
	//Atributos
	private LinkedList<ProductoTienda> _lstProductosTienda=new LinkedList<>();
        
	//Constructores
	
	public GestorProductoTienda() {
		super();
	}

	public GestorProductoTienda(LinkedList<ProductoTienda> _lstProductosTienda) {
		super();
		this._lstProductosTienda = _lstProductosTienda;
	}

	
	//Get y Set
	
	public LinkedList<ProductoTienda> get_lstProductosTienda() {
		return _lstProductosTienda;
	}

	public void set_lstProductosTienda(LinkedList<ProductoTienda> _lstProductosTienda) {
		this._lstProductosTienda = _lstProductosTienda;
	}
	
	
	//CRUD
	
	/**
	 * Descripcion del metodo: Método para el registro de elementos a la lista
	 * @author Adriel Vivas, Wilson Avila
	 * @since 22Febrero2023
	 */
	
	public boolean AgregarProductoTienda(ProductoTienda pTienda) {
		this._lstProductosTienda.add(pTienda);
		return true;
	}
	
	/**
	 * Descripcion del metodo: Método utilizado para eliminar elementos de la ista
	 * @author Adriel Vivas, Wilson Avila
	 * @since 22Febrero2023
	 */

        public boolean Eliminar(int indice){
                this._lstProductosTienda.remove(indice);
                return true;
            }

    /**
     * Descripcion del metodo: Método utilizado para actualizar elementos de la ista
     * @author Adriel Vivas, Wilson Avila
     * @since 22Febrero2023
     */
    
    public boolean ModificarProductoTienda(ProductoTienda pTiendaModificado, int posicion) {
		this._lstProductosTienda.set(posicion, pTiendaModificado);
		return true;
	}

    
    /**
     * Descripcion del metodo: Método utilizado para buscar elementos en la lista
     * @author Adriel Vivas, Wilson Avila
     * @since 22Febrero2023
     */
    
    public ProductoTienda buscarPorCodigo(int codigoPrTienda){
            ProductoTienda productoTiendaEncontrado=null;
            for(int i=0;i<this._lstProductosTienda.size();i++){
                if(this._lstProductosTienda.get(i).getIdProducto()==codigoPrTienda){
                    productoTiendaEncontrado=this._lstProductosTienda.get(i);
                    break;
                }
            }
            return productoTiendaEncontrado;
        }
    
    public ProductoTienda getProductoTiendaPorIndice(int indice) {
		return _lstProductosTienda.get(indice);
	}
    
    public Object[][] getDataArray(){
            Object[][] array=new Object[_lstProductosTienda.size()][4];
            for(int i=0;i<_lstProductosTienda.size();i++){
                array[i][0]=_lstProductosTienda.get(i).getIdProducto();
                array[i][1]=_lstProductosTienda.get(i).getNombre();
                array[i][2]=_lstProductosTienda.get(i).getPrecioVenta();
                array[i][3]=_lstProductosTienda.get(i).getDescripcionProducto();
            }
            return array;
        }
        
        public String getInfoReporteCSV(){
            String resultado="ID Producto ; Nombre Producto ; Precio; Descripcion ;\n";
            for (int i=0; i<_lstProductosTienda.size(); i++){
                resultado +=_lstProductosTienda.get(i).getIdProducto()+";"+   
                        _lstProductosTienda.get(i).getNombre()+";"+
                        _lstProductosTienda.get(i).getPrecioVenta()+";"+
                        _lstProductosTienda.get(i).getDescripcionProducto()+";"+
                        "\n";
            }
            return resultado;
        }
        
            public void generarReportePDF() {
        String[] headers = {"ID Producto", "Nombre Producto", "Precio", "Descripcion"};
        Object[][] data = new Object[_lstProductosTienda.size()][headers.length];
        int i = 0;
        for (ProductoTienda pTienda : _lstProductosTienda) {
            data[i][0] = pTienda.getIdProducto();
            data[i][1] = pTienda.getNombre();
            data[i][2] = pTienda.getPrecioVenta();
            data[i][3] = pTienda.getDescripcionProducto();
            i++;
        }
        AdminPDF adminPDF = new AdminPDF();
        adminPDF.setNombreArchivo("Reporte Productos Tienda");
        adminPDF.exportarPDF(headers, data, "Reporte de Productos de la tienda");
    }
        
        
        public String getInfoReporteTXT(){
            String _resultado="ID Producto \t |   Nombre Producto \t |  Precio \t|  Descripcion \t|\n";
            for(int i=0; i<_lstProductosTienda.size(); i++) {
                _resultado+="__________________________________________________________________________________________________________________\n";
		_resultado +=_lstProductosTienda.get(i).getIdProducto()+"\t |"+
                            _lstProductosTienda.get(i).getNombre()+"\t |" +
                            _lstProductosTienda.get(i).getPrecioVenta()+"\t |" + 
                            _lstProductosTienda.get(i).getDescripcionProducto()+ "\n";
            }
            return _resultado;
        }
        
        public ProductoTienda obtenerProducto(int codigoProducto) {
		ProductoTienda productoEncontrado=null;
		for(int i=0;i<_lstProductosTienda.size(); i++) {
			if(_lstProductosTienda.get(i).getIdProducto()==codigoProducto) {
				productoEncontrado=_lstProductosTienda.get(i);
				break;
			}
			
		}
		return productoEncontrado;
	}
        
        
        public ProductoTienda obtenerProducto(String _nombre) {
		ProductoTienda productoEncontrado=null;
		for(int i=0;i<_lstProductosTienda.size(); i++) {
			if(_lstProductosTienda.get(i).getNombre().toLowerCase().contains(_nombre.toLowerCase())){
				productoEncontrado=_lstProductosTienda.get(i);
				break;
			}
			
		}
		return productoEncontrado;
	}
	
}