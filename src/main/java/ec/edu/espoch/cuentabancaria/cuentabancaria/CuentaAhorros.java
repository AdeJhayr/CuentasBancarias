package ec.edu.espoch.cuentabancaria.cuentabancaria;

public class CuentaAhorros extends Cuenta {

    protected boolean estadoCuenta = true;

    public CuentaAhorros(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);
    }

    @Override
    public boolean consignarDinero(float deposito) {
        boolean resp= false;
        if (estadoCuenta){
            resp=super.consignarDinero(deposito);
        }
        return resp;
    }

    @Override
    public void extractoMensual() {
        if(retiros>4){
            saldo=saldo+1000*(retiros-4);
            super.extractoMensual();
        }
        if (saldo>10000){
            this.estadoCuenta=true;
        }
    }

    @Override
    public void imprimir() {

    }

    @Override
    public boolean retiroDinero(float deposito) {
        boolean resp= false;
        if (estadoCuenta){
            resp=super.retiroDinero(deposito);
        }
        return resp;
    }

    @Override
    public String toString() {
        return "CuentaAhorros{" +super.toString()+ "estadoCuenta=" + estadoCuenta + '}';
    }

}
