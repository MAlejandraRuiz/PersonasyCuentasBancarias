package clases;

import java.util.ArrayList;
import java.util.Random;

public class CuentaBancaria {
    
    private double saldo;
    private Persona titular;
    private int numeroDeCuenta;
    private static ArrayList<CuentaBancaria> listaDeCuentasBancarias = new ArrayList<>();

    
    public CuentaBancaria() {
        listaDeCuentasBancarias = new ArrayList<>();
    }


    public CuentaBancaria(double saldo, Persona titular) {
        this.saldo = saldo;
        this.titular = titular;
        this.numeroDeCuenta = generarNumerodeCuenta();
        listaDeCuentasBancarias.add(this);
    }


    public double getSaldo() {
        return saldo;
    }


    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }


    public Persona getTitular() {
        return titular;
    }


    public void setTitular(Persona titular) {
        this.titular = titular;
    }


    public int getNumeroDeCuenta() {
        return numeroDeCuenta;
    }

    public ArrayList<CuentaBancaria> getListaDeCuentasBancarias() {
        return listaDeCuentasBancarias;
    }

   public int generarNumerodeCuenta(){
        Random random = new Random();
        numeroDeCuenta = 10000 + random.nextInt(900000);
        return numeroDeCuenta;
   }

   public void despliegaInformacion(){
        System.out.println("--- Información de cuenta bancaria ---");
        System.out.println("Titular: "+titular);
        System.out.println("Numero de cuenta: "+numeroDeCuenta);
        System.out.println("Saldo: "+saldo);
        titular.despliegaInformacion();
        
   }
    

   public void despositar(double monto){
     if (monto > 0){
        saldo += monto;
        System.out.println("Deposito realizado con exitos por un monto:   "+monto);
     }
     System.out.println("El deposito debe ser mayor a $0");
   }

   public void retirar(double monto){
    if (monto > 0  && monto < saldo){
        saldo -= monto;
        System.out.println(("Retiro con exito un monto de: "+monto));
    }
    if(monto > saldo){
        System.out.println("El monto a retirar debe ser menor al saldo en la cuenta");
    }
    System.out.println("El monto a retirar debe ser mayor a $0");
   }

   public static void imprimeInformacionDeTodasLasCuentas(){
        for( CuentaBancaria cuenta :listaDeCuentasBancarias){
                cuenta.despliegaInformacion();
                System.out.println("-------------------------------------------");
        }
        
   }
    
}
