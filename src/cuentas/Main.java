/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuentas;

/**
  * Clase principal del programa.
 * Crea una cuenta y ejecuta operaciones basicas de ingreso y retirada.
 * @author Sheila Lopez
 */
public class Main {
/**
 * Punto de entrada del programa.
 * @param args argumentos de linea de comandos (no se usan).
 */
    public static void main(String[] args) {
                
        CCuenta cuenta1;
        double saldoActual;

        cuenta1 = new CCuenta("Antonio López","1000-2365-85-1230456789",2500,0);
        saldoActual = cuenta1.estado();
        System.out.println("El saldo actual es"+ saldoActual );
        operativa_cuenta(cuenta1, 500.50f);
     
    }
    private static void operativa_cuenta(CCuenta cuenta1,float cantidad) {
      try {
            cuenta1.retirar(cantidad);
        } catch (Exception e) {
            System.out.print("Fallo al retirar");
        }
        try {
            System.out.println("Ingreso en cuenta");
            cuenta1.ingresar(cantidad);
        } catch (Exception e) {
            System.out.print("Fallo al ingresar");
        }
}
}
