package atividade2_uc6;

public class FuncionarioHorista extends Funcionario {
   
    private double valorHora;
    private double horasTrabalhadas;
    private double totalSemAumento;
    private double totalReceber;
    
    @Override
    public double totalReceber(){
       totalSemAumento = valorHora*horasTrabalhadas; 
       return totalSemAumento;
    }
     @Override
    public double aplicarAumento(){
        totalReceber();
        totalReceber=totalSemAumento*(1+(porcentagemAumento/100));
        return totalReceber;
    }
    @Override
    public void mostrarDados(){
        System.out.println("Nome: "+nome);
        System.out.println("CPF: "+CPF);
        System.out.println("Endereço: "+endereco);
        System.out.println("Telefone: "+telefone);
        System.out.println("Setor: "+setor);
        System.out.println("Horas trabalhadas: "+horasTrabalhadas);
        System.out.println("Valor da hora: "+valorHora);           
        
    }
    @Override
    public void mostrarPagComAumento(){
        System.out.println("Com o aumento de "+porcentagemAumento+"%, o total a receber é: "+totalReceber);
    }
    @Override
    public void mostrarPagamento(){
        totalReceber();
        System.out.println("Total do pagamento: "+totalSemAumento);
    }

    public double getTotalSemAumento() {
        return totalSemAumento;
    }

    public void setTotalSemAumento(double totalSemAumento) {
        this.totalSemAumento = totalSemAumento;
    }
    

    public double getValorHora() {
        return valorHora;
    }

    public void setValorHora(double valorHora) {
        this.valorHora = valorHora;
    }

    public double getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(double horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public double getTotalReceber() {
        return totalReceber;
    }

    public void setTotalReceber(double totalReceber) {
        this.totalReceber = totalReceber;
    }

    public double getPorcentagemAumento() {
        return porcentagemAumento;
    }

    public void setPorcentagemAumento(double porcentagemAumento) {
        this.porcentagemAumento = porcentagemAumento;
    }        
}
