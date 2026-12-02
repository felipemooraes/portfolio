package atividade3uc6oficial;

public class IPI implements Imposto {
    private double valorProduto;
    private double frete;
    private double seguro;
    private double outrasDespesas;
    private double valorAliquota;

    @Override
    public double calcularImposto(){
        double totalProduto=valorProduto+frete+seguro+outrasDespesas;
        double totalImposto=totalProduto*(valorAliquota/100);
        return totalImposto;
    }

    @Override
    public String mostrarDescricao(){
        return "IPI";
    }

    public double getFrete() {
        return frete;
    }

    public void setFrete(double frete) {
        this.frete = frete;
    }

    public double getSeguro() {
        return seguro;
    }

    public void setSeguro(double seguro) {
        this.seguro = seguro;
    }

    public double getOutrasDespesas() {
        return outrasDespesas;
    }

    public void setOutrasDespesas(double outrasDespesas) {
        this.outrasDespesas = outrasDespesas;
    }

    public double getValorAliquota() {
        return valorAliquota;
    }

    public void setValorAliquota(double valorAliquota) {
        this.valorAliquota = valorAliquota;
    }

    public double getValorProduto() {
        return valorProduto;
    }

    public void setValorProduto(double valorProduto) {
        this.valorProduto = valorProduto;
    }
}