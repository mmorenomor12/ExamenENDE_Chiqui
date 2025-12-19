package Examen;

/**
 * Clase Vehiculo.
 * 
 * Representa un vehículo disponible para alquiler o préstamo.
 * Contiene información básica como la matrícula, la marca,
 * el modelo y el importe del préstamo.
 */
public class Vehiculo {

    /** Matrícula del vehículo */
    private String matricula;

    /** Marca del vehículo */
    private String marca;

    /** Modelo del vehículo */
    private String modelo;

    /** Importe del préstamo o alquiler */
    private Double prestamo;

    /**
     * Constructor de la clase Vehiculo.
     * 
     * Inicializa un vehículo con todos sus atributos.
     * 
     * @param matricula matrícula del vehículo
     * @param marca marca del vehículo
     * @param modelo modelo del vehículo
     * @param prestamo importe del préstamo o alquiler
     */
    public Vehiculo(String matricula, String marca, String modelo, Double prestamo) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.prestamo = prestamo;
    }

    /**
     * Devuelve la matrícula del vehículo.
     * 
     * @return matrícula del vehículo
     */
    public String getMatricula() {
        return matricula;
    }

    /**
     * Modifica la matrícula del vehículo.
     * 
     * @param matricula nueva matrícula
     */
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    /**
     * Devuelve la marca del vehículo.
     * 
     * @return marca del vehículo
     */
    public String getMarca() {
        return marca;
    }

    /**
     * Modifica la marca del vehículo.
     * 
     * @param marca nueva marca
     */
    public void setMarca(String marca) {
        this.marca = marca;
    }

    /**
     * Devuelve el modelo del vehículo.
     * 
     * @return modelo del vehículo
     */
    public String getModelo() {
        return modelo;
    }

    /**
     * Modifica el modelo del vehículo.
     * 
     * @param modelo nuevo modelo
     */
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    /**
     * Devuelve el importe del préstamo.
     * 
     * @return importe del préstamo
     */
    public Double getPrestamo() {
        return prestamo;
    }

    /**
     * Modifica el importe del préstamo.
     * 
     * @param prestamo nuevo importe del préstamo
     */
    public void setPrestamo(Double prestamo) {
        this.prestamo = prestamo;
    }

    /**
     * Devuelve una representación en texto del vehículo.
     * 
     * @return cadena con los datos del vehículo
     */
    @Override
    public String toString() {
        return "Vehiculo [matricula=" + matricula +
               ", marca=" + marca +
               ", modelo=" + modelo +
               ", prestamo=" + prestamo + "]";
    }
}
