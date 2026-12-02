
package atividade2_uc6;

public abstract class Funcionario {
   protected String nome;
   protected String CPF;
   protected String endereco;
   protected int telefone;
   protected String setor;
   protected double porcentagemAumento;
    
    public abstract double totalReceber();
    
    public abstract double aplicarAumento();
    
    public abstract void mostrarDados();
    
    public abstract void mostrarPagamento();
            
    public abstract void mostrarPagComAumento();
}
