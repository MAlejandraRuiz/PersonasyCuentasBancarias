import clases.CuentaBancaria;
import clases.Persona;

public class App {
    public static void main(String[] args) {

        Persona persona1 = new Persona("Alejandra Ruiz", 27);
        Persona persona2 = new Persona("Rafael Ruiz", 25);
        Persona persona3 = new Persona("Carmelo Ruiz", 54);

        CuentaBancaria cuenta1 = new CuentaBancaria(15000, persona1);
        CuentaBancaria cuenta2 = new CuentaBancaria(20000, persona2);
        CuentaBancaria cuenta3 = new CuentaBancaria(10000, persona3);

        System.out.println(cuenta1.getTitular());
        System.out.println(cuenta1.getSaldo());
        cuenta1.despliegaInformacion();

        cuenta1.despositar(1000);
        cuenta1.retirar(2000);
        cuenta1.despliegaInformacion();

        CuentaBancaria.imprimeInformacionDeTodasLasCuentas();

    }
}
