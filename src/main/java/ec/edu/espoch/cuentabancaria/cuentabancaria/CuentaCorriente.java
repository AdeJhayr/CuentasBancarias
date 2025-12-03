package ec.edu.espoch.cuentabancaria.cuentabancaria;

public class CuentaCorriente extends Cuenta {

    protected float sobreGiro = 0;

    public CuentaCorriente(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);
    }

    //metodos
    public boolean consignarDinero(float deposito) {
        return false;
    }

    @Override
    public void extractoMensual() {

    }

    @Override
    public void imprimir() {

    }

    @Override
    public boolean retiroDinero(float retiro) {
        return false;
    }

    @Override
    public String toString() {
        return "CuentaCorriente{"+super.toString() + "sobreGiro=" + sobreGiro + '}';
    }

}
