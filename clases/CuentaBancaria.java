package clases;

import java.util.ArrayList;
import java.util.Random;

public class CuentaBancaria {
    //attributo
    private double saldo; //Representa el saldo disponible en la cuenta.
    private  Persona titular; //instancia de la clase Persona
    private int numeroDeCuenta; //Representa el número de cuenta.
    
    //Lista estatica de cuentas
    public static ArrayList<CuentaBancaria> listaDeCuentaBancarias = new ArrayList<CuentaBancaria>();

    //Constructor
    public CuentaBancaria(double saldoInicial, Persona titular){
        this.saldo = saldoInicial;
        this.titular = titular;
        this.numeroDeCuenta = generarNumeroCuenta();
        listaDeCuentaBancarias.add(this);
    }

    //GENERADOR DE NUMERO DE CUENTA ALEATORIO
    private int generarNumeroCuenta(){
        Random rand = new Random();
        return 100000 + rand.nextInt(900000);
    }

    //Getters
    public double getSaldo(){
        return saldo;
    }

    public Persona getTitular(){
        return titular;
    }

    public int getNumeroCuenta(){
        return numeroDeCuenta;
    }

    //Setter
    public void setSaldo(double saldo){
        this.saldo = saldo;
    }

    public void setTitular(Persona titular){
        this.titular = titular;
    }

    
    public void setTitular(int numeroDeCuenta){
        this.numeroDeCuenta = numeroDeCuenta;
    }

    //Metodos de operacion
    public void depositar(double monto){
        if (monto >0) {
            saldo += monto;
        }
    }

    public void retirar(double monto){
        if (monto > 0 && monto <= saldo ) {
            saldo -= monto;
        }else {
            System.out.println("Fondo insuficiente para retirar $ " + monto );
        }
    }

    public void desplegarInformacion(){
        System.out.println("Numero de cuenta: " + numeroDeCuenta);
        System.out.println("saldo: $" + saldo);
        System.out.println("titular:" );
        titular.desplegarInformacion();
        System.out.println("----------------------------");
    }

    public static void imprimeIndormacionDeTodasLasCuentas(){
        System.out.println("informacion de todas las cuentas bancarias ");
        for(CuentaBancaria cuenta: listaDeCuentaBancarias){
            cuenta.desplegarInformacion();
        }
    }
}
