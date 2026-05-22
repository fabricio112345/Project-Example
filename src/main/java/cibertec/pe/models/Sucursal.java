package cibertec.pe.models;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table (name = "tbl_sucursal")
public class Sucursal {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column (name = "cod_Sucursal")
	private int codigo;
	
	@Column (name = "nom_Sucursal")
	private String nombre;
	
	@OneToOne
	@JoinColumn(
			name = "id_Employee",
			referencedColumnName = "id_Employee"
	)
	private Employee employee;

	public Sucursal() {}

	public Sucursal(int codigo, String nombre, Employee employee) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.employee = employee;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}
}
