package Model;

public class Multa {


    private double valorMulta;
    private int diasAtraso;

    public Multa(double valorMulta, int diasAtraso) {
        this.valorMulta = valorMulta;
        this.diasAtraso = diasAtraso;
    }

    public int getDiasAtraso() {
        return diasAtraso;
    }

    public void setDiasAtraso(int diasAtraso) {
        this.diasAtraso = diasAtraso;
    }

    public double getValorMulta() {
        return valorMulta;
    }

    public void setValorMulta(double valorMulta) {
        this.valorMulta = valorMulta;
    }
    public double calculatMulta(){

        return valorMulta * diasAtraso;

    }
    public void mostrarDados(){
        System.out.println("valor multa R$: " + getValorMulta());
        System.out.println("dias de atraso: " + getDiasAtraso());
        System.out.println("multa total: " + calculatMulta());
    }
}





