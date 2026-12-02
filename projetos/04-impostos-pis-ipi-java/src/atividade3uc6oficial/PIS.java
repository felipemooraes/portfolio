package atividade3uc6oficial;

public class PIS implements Imposto{
    double totalDebito;
    double totalCredito;

    @Override
    public double calcularImposto(){
       double totalImposto=(totalDebito-totalCredito)*0.0165; 
       return totalImposto;
    }

    @Override
    public String mostrarDescricao(){
        return "PIS";
    }

    public double getTotalDebito() {
        return totalDebito;
    }

    public void setTotalDebito(double totalDebito) {
        this.totalDebito = totalDebito;
    }

    public double getTotalCredito() {
        return totalCredito;
    }

    public void setTotalCredito(double totalCredito) {
        this.totalCredito = totalCredito;
    }
}