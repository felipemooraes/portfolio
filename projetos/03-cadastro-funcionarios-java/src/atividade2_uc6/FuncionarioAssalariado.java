package atividade2_uc6;

public class FuncionarioAssalariado extends Funcionario {
    private double salarioMensal;
    private double totalReceber;
    
    
    @Override
    public double totalReceber(){
        return salarioMensal;
        
    }
    @Override
    public double aplicarAumento(){
        totalReceber=salarioMensal*(1+(porcentagemAumento/100));
        return totalReceber;
    }
    @Override
    public void mostrarDados(){
        System.out.println("Nome: "+nome);
        System.out.println("CPF: "+CPF);
        System.out.println("Endereço: "+endereco);
        System.out.println("Telefone: "+telefone);
        System.out.println("Setor: "+setor);        
    }
    @Override
    public void mostrarPagComAumento(){
        System.out.println("Com o aumento de "+porcentagemAumento+"%, o total a receber é: "+totalReceber);
    }
    @Override
    public void mostrarPagamento(){
        System.out.println("Total do pagamento: "+salarioMensal);
    }

    public double getSalarioMensal() {
        return salarioMensal;
    }

    public void setSalarioMensal(double salarioMensal) {
        this.salarioMensal = salarioMensal;
    }

    public double getPorcentagemAumento() {
        return porcentagemAumento;
    }

    public void setPorcentagemAumento(double porcentagemAumento) {
        this.porcentagemAumento = porcentagemAumento;
    }
}
