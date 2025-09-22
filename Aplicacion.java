import clases.CuentaBancaria;
import clases.Persona;

public class Aplicacion {
    public static void main (String [] args){
        //crear personas
        Persona p1 = new Persona("johan", 25);
        Persona p2 = new Persona("marisol", 22);
        Persona p3 = new Persona("camilo", 22);

    //Crear cuentas bancarias
    CuentaBancaria c1 = new CuentaBancaria(6500, p1);
    CuentaBancaria c2 = new CuentaBancaria(150, p2);
    CuentaBancaria c3 = new CuentaBancaria(1500, p3);


    //Operaciones
    c1.depositar((300));
    c2.retirar((500)); // debería mostrar fondos insuficientes
    c3.depositar((500));

    //Monstrar saldos actualizados 
    System.out.println("saldos actualizados");
    System.out.println("Cuneta 1= $" + c1.getSaldo());
    System.out.println("Cuneta 2= $" + c2.getSaldo());
    System.out.println("Cuneta 3= $" + c3.getSaldo());
    
    //Mostrar toda la informacion
    CuentaBancaria.imprimeIndormacionDeTodasLasCuentas();
    }    
}
