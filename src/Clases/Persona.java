package Clases;

import java.io.Serializable;

public abstract class Persona implements Serializable {
	private int _id;
	private String _nombres;
	private String _apellidos;
	private int _edad;
	
	public Persona() {
		super();
	}

	public Persona(int _id, String _nombres, String _apellidos, int _edad) {
		super();
		this._id = _id;
		this._nombres = _nombres;
		this._apellidos = _apellidos;
		this._edad = _edad;
	}

	public int get_id() {
		return _id;
	}

	public void set_id(int _id) {
		this._id = _id;
	}

	public String get_nombres() {
		return _nombres;
	}

	public void set_nombres(String _nombres) {
		this._nombres = _nombres;
	}

	public String get_apellidos() {
		return _apellidos;
	}

	public void set_apellidos(String _apellidos) {
		this._apellidos = _apellidos;
	}

	public int get_edad() {
		return _edad;
	}

	public void set_edad(int _edad) {
		this._edad = _edad;
	}

	@Override
	public String toString() {
		return "\nid: " + _id + "\nNombres: " + _nombres + "\nApellidos: " + _apellidos + "\nEdad: " + _edad;
	}
	

}
