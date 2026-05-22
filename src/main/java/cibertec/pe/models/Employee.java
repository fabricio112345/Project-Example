package cibertec.pe.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

@Entity
@Table (name = "tbl_employee")
public class Employee {
	@Id
	@Column (name = "id_Employee")
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private int Id;
	
	@Column (name = "nom_Employee", nullable = false, length = 20)
	private String nombre;
	
	@Column (name = "correo", unique = true, length = 30)
	private String Correo;

	public Employee() {
	}

	public Employee(int id, String nombre, String correo) {
		super();
		Id = id;
		this.nombre = nombre;
		Correo = correo;
	}

	public int getId() {
		return Id;
	}

	public void setId(int id) {
		Id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCorreo() {
		return Correo;
	}

	public void setCorreo(String correo) {
		Correo = correo;
	}
	
}
