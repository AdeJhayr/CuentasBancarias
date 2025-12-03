package ec.edu.espoch.cuentabancaria.cuentabancaria;

public class Cuenta {

    protected float saldo;
    protected int consignaciones = 0;
    protected int retiros = 0;
    protected float tasaAnual;
    protected float comisionMensual = 0;

    public Cuenta(float saldo, float tasaAnual) {
        this.saldo = saldo;
        this.tasaAnual = tasaAnual;
    }

    public boolean consignarDinero(float cantidad) {
        saldo=cantidad + saldo;
        return true;
    }

    public boolean retiroDinero(float cantidad) {
        boolean resp=false;
        if(cantidad<=saldo){
        saldo=saldo-cantidad;
        resp=true;
        }
        return resp;
    }

    public float calculoInteres() {
        float interes;
        interes= saldo*tasaAnual/12;
        return interes;
    }

    public void extractoMensual() {
        calculoInteres();
        saldo=saldo-calculoInteres();
    }

    public void imprimir() {
        
    }

    @Override
    public String toString() {
        return "Cuenta{" + "saldo=" + saldo + ", consignaciones=" + consignaciones + ", retiros=" + retiros + ", tasaAnual=" + tasaAnual + ", comisionMensual=" + comisionMensual + '}';
    }

}
