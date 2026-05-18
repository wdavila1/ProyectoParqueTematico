package Gestiones;

import java.util.LinkedList;

import Clases.Empleado;
import Util.AdminFechas;
import Util.AdminPDF;
import java.io.Serializable;

public class GestorEmpleado implements Serializable{
	
	//Atributo
	private LinkedList<Empleado> _lstEmpleado = new LinkedList<>();

	//Constructores
	
	public GestorEmpleado() {
		super();
	}
	
	//Get y Set
	
	public LinkedList<Empleado> getLstEmpleado() {
		return _lstEmpleado;
	}

	public void setLstEmpleado(LinkedList<Empleado> lstEmpleado) {
		this._lstEmpleado = lstEmpleado;
	}

	//CRUD
	
	/**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para agregar un empleado a la coleccion
	 * @param emp a agregar
	 * @return true si se agrego correctamente y false si no
	 */
	public boolean Agregar(Empleado emp) {
		this._lstEmpleado.add(emp);
		return true;
	}
	
	

	
	/**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para modificar un empleado de la coleccion
	 * @param posicion del empleado en la coleccion
	 * @param empModificar se modificara en la coleccion
	 * @return true si se modifico correctamente y false si no
	 */
	public boolean Modificar(Empleado empModificar, int posicion) {
		this._lstEmpleado.set(posicion, empModificar);
		return true;
	}
	
	/**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para eliminar un empleado de la coleccion
	 * @param indice del empleado a eliminar
	 * @return true si se elimino correctamente y false si no
	 */
	public boolean Eliminar(int indice){
            this._lstEmpleado.remove(indice);
            return true;
        }
	
	/**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para buscar un empleado en la coleccion
	 * @param codigoEmpleado del empleado que se esta buscando
	 * @return "-1" si no se encontro el empleado y la posicion en la coleccion si se encontro
	 */
	public Empleado buscarPorCodigo(int codigoEmpleado){
            Empleado empleadoEncontrado=null;
            for(int i=0;i<this._lstEmpleado.size();i++){
                if(this._lstEmpleado.get(i).get_id()==codigoEmpleado){
                    empleadoEncontrado=this._lstEmpleado.get(i);
                    break;
                }
            }
            return empleadoEncontrado;
        }
	
	/**
	 * Autor: Wilson Avila y Adriel Vivas
	 * Fecha: 20/03/2023
	 * Metodo para imprimir la coleccion en la consola
	 */
	public void imprimirTodos() {
		for(int i=0; i<_lstEmpleado.size(); i++) {
			System.out.println(_lstEmpleado.get(i));
		}
	}
	
	/**
	 * Autor: WilsonAvila y Adriel Vivas
	 * Fecha: 22/03/2023
	 * Metodo para buscar un visitante de la coleccion
	 * @param indice que ocupa en la coleccion
	 * @return el objeto cliente de la posicion ingresada de la coleccion
	 */
	public Empleado getEmpleadoPorIndice(int indice) {
		return _lstEmpleado.get(indice);
	}
        
        public Object[][] getDataArray(){
            Object[][] array=new Object[_lstEmpleado.size()][11];
            for(int i=0;i<_lstEmpleado.size();i++){
                array[i][0]=_lstEmpleado.get(i).get_id();
                array[i][1]=_lstEmpleado.get(i).get_nombres();
                array[i][2]=_lstEmpleado.get(i).get_apellidos();
                array[i][3]=_lstEmpleado.get(i).get_edad();
                array[i][4]=_lstEmpleado.get(i).getTelefono();
                array[i][5]=_lstEmpleado.get(i).getEmail();
                array[i][6]= AdminFechas.DateToString(_lstEmpleado.get(i).getFechaDeRegistro());
                array[i][7]= _lstEmpleado.get(i).getGenero();
                array[i][8]= _lstEmpleado.get(i).getPuestoEmpleado().getNombrePuesto();
                array[i][9]= _lstEmpleado.get(i).getPuestoEmpleado().getSalario();
                array[i][10]= _lstEmpleado.get(i).getHorarioEmpleado().getNombreHorario();
            }
            return array;
        }
        
        
        public String getInfoReporteCSV(){
            String resultado="ID Empleado ; Nombres ; Apellidos ; Edad ; Telefono ; Email ; Fecha de Registro; Genero; Puesto; Salario; Horario;\n";
            for (int i=0; i<_lstEmpleado.size(); i++){
                resultado +=_lstEmpleado.get(i).get_id()+";"+   
                        _lstEmpleado.get(i).get_nombres()+";"+
                        _lstEmpleado.get(i).get_apellidos()+";"+
                        _lstEmpleado.get(i).get_edad()+";"+
                        _lstEmpleado.get(i).getTelefono()+";"+
                        _lstEmpleado.get(i).getEmail()+";"+
                        _lstEmpleado.get(i).getFechaDeRegistro()+";"+
                        _lstEmpleado.get(i).getGenero()+";"+
                        _lstEmpleado.get(i).getPuestoEmpleado().getNombrePuesto()+";"+
                        _lstEmpleado.get(i).getPuestoEmpleado().getSalario()+";"+
                        _lstEmpleado.get(i).getHorarioEmpleado().getNombreHorario()+";"+
                        "\n";
            }
            return resultado;
        }
        
        public void generarReportePDF() {
            String[] headers = {"ID", "Nombres", "Apellidos", "Edad", "Telefono", "Email", "Fecha de registro", "Genero", "Puesto", "Salario", "Horario"};
            Object[][] data = new Object[_lstEmpleado.size()][headers.length];
            int i = 0;
            for (Empleado empleado : _lstEmpleado) {
                data[i][0] = empleado.get_id();
                data[i][1] = empleado.get_nombres();
                data[i][2] = empleado.get_apellidos();
                data[i][3] = empleado.get_edad();
                data[i][4] = empleado.getTelefono();
                data[i][5] = empleado.getEmail();
                data[i][6] = AdminFechas.DateToString(empleado.getFechaDeRegistro());
                data[i][7] = empleado.getGenero();
                data[i][8] = empleado.getPuestoEmpleado().getNombrePuesto();
                data[i][9] = empleado.getPuestoEmpleado().getSalario();
                data[i][10] = empleado.getHorarioEmpleado().getNombreHorario();
                i++;
            }
            AdminPDF adminPDF = new AdminPDF();
            adminPDF.setNombreArchivo("Reporte Empleados");
            adminPDF.exportarPDF(headers, data, "Reporte de Empleados");
        }
        
        public String getInfoReporteTXT(){
            String _resultado="ID Empleado \t |   Nombres \t |  Apellidos \t|  Edad \t|  Telefono \t|  Email \t|  Fecha de registro \t|  Genero \t|  Puesto \t|  Salario \t|  Horario \t| \n";
            for(int i=0; i<_lstEmpleado.size(); i++) {
                _resultado+="________________________________________________________________________________________________________________________________________________________________________\n";
		_resultado +=_lstEmpleado.get(i).get_id()+"\t |"+
                            _lstEmpleado.get(i).get_nombres() +"\t |" +
                            _lstEmpleado.get(i).get_apellidos()+"\t |" + 
                            _lstEmpleado.get(i).get_edad()+"\t |" + 
                            _lstEmpleado.get(i).getTelefono()+"\t |" + 
                            _lstEmpleado.get(i).getEmail()+"\t |" +
                             AdminFechas.DateToString(_lstEmpleado.get(i).getFechaDeRegistro())+"\t |" +
                             _lstEmpleado.get(i).getGenero()+ "\t |" +
                             _lstEmpleado.get(i).getPuestoEmpleado().getNombrePuesto()+ "\t |" +
                             _lstEmpleado.get(i).getPuestoEmpleado().getSalario()+ "\t |" +
                             _lstEmpleado.get(i).getHorarioEmpleado().getNombreHorario()+ "\t |" + "\n";
                 }
            return _resultado;
        }
        
}
