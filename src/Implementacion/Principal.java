package Implementacion;



import Clases.*;
import Gestiones.*;
import java.util.LinkedList;
import java.util.Scanner;

public class Principal {
/*
	public static void main(String[] args) {
		//Declaracion de centinelas
		boolean centinelaPrincipal=true;
		
		boolean centinelaVisitante=true, centinelaEmpleado=true;
		//Declaracion de la clase Scanner.
		Scanner sc=new Scanner(System.in);
		Scanner sc1=new Scanner(System.in);
		//Declaracion de atributos visitante
		String alturaVisitante,pesoVisitante,nombres,apellidos;
		int edad,id;
		Empleado puestoEmpleado;
		//Declaracion atributos empleado
		String horarioEmpleado;
	
	
		//Declaracion de las variables de las atracciones
		String capaciMaxPersonas,ubicacionAtraccion,tiempoDuraciónAtraccion;
		//Variables para almacenar las opciones del usuario.
		int opcionVisitante, opcionEmpleado;
		int opcionPrincipal;
		int opcionParque;

		//Instancias de gestion
		GestorVisitante gestorVisitante = new GestorVisitante();
		GestorEmpleado gestorEmpleado = new GestorEmpleado();
		GestorBoleto gestorBoleto = new GestorBoleto();
		GestorEvento gestorEvento = new GestorEvento();
		GestorAtraccion gestorAtraccion = new GestorAtraccion();
		GestorTienda gestorTienda = new GestorTienda();
		GestorFactura gestorFactura = new GestorFactura();
		
		Visitante cli1 = new Visitante();
		cli1.set_nombres("Marco");
		cli1.set_apellidos("Midence");
		cli1.set_id(1);
		
		gestorVisitante.AgregarCliente(cli1);
		
              
		
		
		
		
		

		
		
		FormaPago fpago1= new FormaPago("1", "puntos");
		Factura factura1=new Factura();
		factura1.set_visitante(cli1);
		factura1.set_formaPago(fpago1);

		
		//Detalle Factura
		DetalleFactura detalleFac1 =new DetalleFactura();
		detalleFac1.set_cantidad(20);
		
		factura1.agregarDetalleFactura(detalleFac1);
		
		GestorFactura gfactura=new GestorFactura();
		
		System.out.println("----------------Cliente antes de factura--------");
		
		System.out.println(cli1);
		
		System.out.println("----------------Cliente despues de factura--------");
		
		gfactura.agregarFactura(factura1);
		
		System.out.println(cli1);
		
		
		System.out.println("----------------Factura--------");
		
	
//Menu Principal

		while(centinelaPrincipal) {
			System.out.println("Meno Principal");
			System.out.println("1- Gestion del parque");
			System.out.println("2- Gestion de Visitantes");
			System.out.println("3- Gestion de Empleados");
			System.out.println("4- Salir");
			opcionPrincipal=sc.nextInt();
		//switch de la opcion principal
		switch(opcionPrincipal) {			
			case 1: 
					while(centinelaPrincipal) { 	
					System.out.println("Gestion del parque");
					System.out.println("1- Agregar");
					System.out.println("2- Modificar");
					System.out.println("3- Eliminar");
					System.out.println("4- Buscar");
					System.out.println("5- Salir");
					opcionParque=sc.nextInt();    
					//switch de la opciones 
					switch(opcionParque) {
						case 1: //agregar 
					        System.out.println("agregar una nueva Atraccion");
					        
					        System.out.println("se llama:");
						case 2://modificar
							sc.nextLine();			
							System.out.println("No se puede modificar");
							
						case 3://eliminar 
							String eliminarAtraccion;
							//Solicitar el ingreso 
							System.out.println("Eliminar Atraccion");

							eliminarAtraccion=sc1.nextLine();
							
							if(gestorAtraccion.eliminarAtraccion(null)) {
								System.out.println("Atraccion eliminado correctamente");
							}
							else {
								System.out.println("Error al eliminar ");
							}
							
							break;	
							
						case 4: //Buscar 
							
							//Variable para almacenar 
							int idAtraccion;
							
							//Solicitando el nomero de cuenta
							Atraccion atraccion1=new Atraccion();
							
							System.out.println("Buscar ");
							System.out.println("Ingrese el codigo: ");
							idAtraccion=sc.nextInt();
							
							atraccion1.set_idAtraccion(idAtraccion);
					
							Atraccion buscarAtraccionPorId = gestorAtraccion.buscarAtraccionPorId(idAtraccion);
							
							if(buscarAtraccionPorId==null) {
							}
							else {
								System.out.println();
							}
							
							break;		
							
	 						
						case 5: //Opcion salir 
							centinelaPrincipal=false;
							break;
						default:
							System.out.println("Opcion incorrecta");
							break;
							
					}	//Fin de switch de la opc
				}
			}
		}
	}

*/
}
