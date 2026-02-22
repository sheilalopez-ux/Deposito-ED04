/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuentas;

/**
 * clase que representa una cuenta bancaria.
 * permite ingresar y retirar dienro, permite consultar el saldo.
 * @author Sheila Lopez
 */
public class CCuenta {

/** Nombre del titular de la cuenta. */
    private String nombre;
/**
 * Numero de cuenta bancaria.
 */    
    private String cuenta;
    /**
     * saldo disponible en la cuenta.
     */
    private double saldo;
    /**
     * Tipo de interes aplicado a la cuenta.
     */
    private double tipoInterés;
//getter y setters
    /**
 * Establece el nombre del titular.
 * @param nombre Nuevo nombre del titular.
 */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
 * Establece el número de cuenta.
 * @param cuenta Nuevo numero de cuenta.
 */
    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }
/**
 * Establece el saldo de la cuenta.
 * @param saldo Nuevo saldo.
 */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
/**
 * Establece el tipo de interes de la cuenta.
 * @param tipoInteres Nuevo tipo de interes.
 */
    public void setTipoInterés(double tipoInteres) {
        this.tipoInterés = tipoInteres;
    }
/**
 * Devuelve el nombre del titular.
 * @return Nombre del titular.
 */
    public String getNombre() {
        return nombre;
    }
/**
 * Devuelve el numero de cuenta.
 * @return Numero de cuenta.
 */
    public String getCuenta() {
        return cuenta;
    }
/**
 * Devuelve el saldo actual.
 * @return Saldo actual.
 */
    public double getSaldo() {
        return saldo;
    }
/**
 * Devuelve el tipo de interes.
 * @return Tipo de interes.
 */
    public double getTipoInterés() {
        return tipoInterés;
    }
/**
 * Constructor vacío de la clase CCuenta.
 */
    public CCuenta()
    {
    }
/**
 * Constructor de paramtros para inicializar la cuenta.
 * @param nom Nombre del titular.
 * @param cue Numero de cuenta.
 * @param sal Saldo inicial.
 * @param tipo Tipo de interes.
 */
    public CCuenta(String nom, String cue, double sal, double tipo)
    {
        nombre =nom;
        cuenta=cue;
        saldo=sal;
        tipoInterés = tipo;
    }
/**
 * devuelve el saldo actual de la cuenta
 * @return saldo actual 
 */
    public double estado()
    {
        return saldo;
    }
    /**
     * 
     * @param cantidad Cantidad a ingresar.
     * @throws Exception si la cantidad es negativa.
     */

    public void ingresar(double cantidad) throws Exception
    {
        if (cantidad<0)
            throw new Exception("No se puede ingresar una cantidad negativa");
        saldo = saldo + cantidad;
    }
    /**
 * Ingresa una cantidad en la cuenta.
 *
 * @param cantidad Cantidad a ingresar.
 * @throws Exception si la cantidad es negativa.
 */
    public void retirar(double cantidad) throws Exception
    {
        if (cantidad <= 0)
            throw new Exception ("No se puede retirar una cantidad negativa");
        if (estado()< cantidad)
            throw new Exception ("No se hay suficiente saldo");
        saldo = saldo - cantidad;
    }
}
