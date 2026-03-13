package cuentas;
/**
 * Clase que representa una cuenta bancaria. 
 * Contiene los datos del titular, número de cuenta, saldo y tipo de interés.
 * Permite realizar operaciones de gestión como ingresos y retiradas.
 * * @author Sergio Jaime Nueno
 * @version 1.0
 */
public class CCuenta {

	/** Nombre del titular de la cuenta */
    private String nombre;
    /** Número completo de la cuenta bancaria */
    private String cuenta;
    /** Saldo actual disponible en la cuenta */
    private double saldo;
    /** Tipo de interés aplicado a la cuenta */
    private double tipoInterés;

    public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCuenta() {
		return cuenta;
	}

	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	public double getTipoInterés() {
		return tipoInterés;
	}

	public void setTipoInterés(double tipoInterés) {
		this.tipoInterés = tipoInterés;
	}

	public CCuenta()
    {
    }

    public CCuenta(String nom, String cue, double sal, double tipo)
    {
        nombre =nom;
        cuenta=cue;
        saldo=sal;
    }

    /**
     * Método que devuelve el saldo actual de la cuenta.
     * @return El saldo disponible en formato double.
     */
    public double estado() {
        return saldo;
    }

    /**
     * Método para ingresar dinero. Incrementa el saldo de la cuenta.
     * @param cantidad El monto a ingresar en la cuenta.
     * @throws Exception Salta si la cantidad es negativa.
     */
    public void ingresar(double cantidad) throws Exception {
    
        if (cantidad<0)
            throw new Exception("No se puede ingresar una cantidad negativa");
        saldo = saldo + cantidad;
    }

    /**
     * Método para retirar dinero. Reduce el saldo de la cuenta.
     * @param cantidad El monto a retirar.
     * @throws Exception Salta si la cantidad es negativa o si no hay saldo suficiente.
     */
    public void retirar(double cantidad) throws Exception {
    	
    }
    {
        if (cantidad <= 0)
            throw new Exception ("No se puede retirar una cantidad negativa");
        if (estado()< cantidad)
            throw new Exception ("No se hay suficiente saldo");
        saldo = saldo - cantidad;
    }
}
