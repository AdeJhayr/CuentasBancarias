

package ec.edu.espoch.cuentabancaria;

import ec.edu.espoch.cuentabancaria.cuentabancaria.CuentaAhorros;
import ec.edu.espoch.cuentabancaria.cuentabancaria.CuentaCorriente;

public class CuentaBancaria {

    public static void main(String[] args) {
        CuentaAhorros cuenta1Ahorros1 = new CuentaAhorros(0, 0);
        System.out.println(cuenta1Ahorros1);
        CuentaCorriente Cuenta2 =new CuentaCorriente(100, 213);
        System.out.println(Cuenta2);
    }
}
