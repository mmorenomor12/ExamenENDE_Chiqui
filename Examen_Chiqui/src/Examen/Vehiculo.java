package Examen;

public class Vehiculo {
	
	String matricula;
	String marca;
	String modelo;
	Double prestamo;
	
	public Vehiculo(String matricula, String marca,String modelo,Double prestamo) {
		this.matricula = matricula;
		this.marca = marca;
		this.modelo = modelo;
		this.prestamo = prestamo;
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public Double getPrestamo() {
		return prestamo;
	}

	public void setPrestamo(Double prestamo) {
		this.prestamo = prestamo;
	}

	@Override
	public String toString() {
		return "Vehiculo [matricula=" + matricula + ", marca=" + marca + ", modelo=" + modelo + ", prestamo=" + prestamo
				+ "]";
	}
	
	
	
}
