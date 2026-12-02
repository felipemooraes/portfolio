
package atividade2_uc6;
import java.util.Scanner;

public class Atividade2_UC6 {

    public static void main(String[] args) {
    String tipoFuncionario;
    int i = 0;
    int j = 0;
 
    Scanner entrada = new Scanner(System.in);
    Funcionario[] lista = new Funcionario[10];
    
        System.out.println("---Olá, seja bem vindo ao sistema de cadastro de funcionários.---");
        while(i<10){
            System.out.println("Qual tipo de funcionario você deseja cadastrar agora?");
            System.out.println("[A]ssalariado ou [H]orista");
            tipoFuncionario = entrada.nextLine();
            if(tipoFuncionario.equalsIgnoreCase("A")){
                
                //primeiro instancio o novo funcionario assalariado
                FuncionarioAssalariado func = new FuncionarioAssalariado();    
                System.out.println("Digite o nome do funcionário: ");
                func.nome=entrada.nextLine();
                System.out.println("Digite o CPF do funcionário: ");
                func.CPF=entrada.nextLine();
                System.out.println("Digite o endereco do funcionário: ");
                func.endereco=entrada.nextLine();
                System.out.println("Digite o telefone do funcionário: ");
                func.telefone=entrada.nextInt();
                entrada.nextLine();
                System.out.println("Digite o setor do funcionário: ");
                func.setor=entrada.nextLine();
                System.out.println("Digite o salário mensal do funcionário: ");
                func.setSalarioMensal(entrada.nextDouble());
                entrada.nextLine();
                //e depois guardo dentro do array
                lista[i]=func; 
                i++;
            }else {
                if(tipoFuncionario.equalsIgnoreCase("H")){
                //primeiro instancio o novo funcionario horista
                FuncionarioHorista func = new FuncionarioHorista();    
                System.out.println("Digite o nome do funcionário: ");
                func.nome=entrada.nextLine();
                System.out.println("Digite o CPF do funcionário: ");
                func.CPF=entrada.nextLine();
                System.out.println("Digite o endereco do funcionário: ");
                func.endereco=entrada.nextLine();
                System.out.println("Digite o telefone do funcionário: ");
                func.telefone=entrada.nextInt();
                entrada.nextLine();
                System.out.println("Digite o setor do funcionário: ");
                func.setor=entrada.nextLine();
                System.out.println("Digite a quantidade de horas trabalhadas do funcionário: ");
                func.setHorasTrabalhadas(entrada.nextDouble());
                entrada.nextLine();
                System.out.println("Digite o valor da hora do funcionário: ");
                func.setValorHora(entrada.nextDouble());
                entrada.nextLine();
                //e depois guardo dentro do array
                lista[i]=func; 
                i++;
                }else{
                    System.out.println("Digite uma letra válida (dica: A ou H).");
                }
            }
        }
        while(j<10){
            System.out.println("\nInformações do funcionário "+(j+1));
         lista[j].mostrarDados();
         lista[j].mostrarPagamento();
         j++;
        }
        System.out.println("De quanto você quer que seja o aumento? Obs: ele será aplicado a todos os funcionários.");
        double porcentagem = entrada.nextDouble();
        entrada.nextLine();
        for(var k=0; k<lista.length; k++){
            lista[k].porcentagemAumento=porcentagem;
            lista[k].aplicarAumento();
        }
        System.out.println("Após o aumento os as informações de pagamento ficaram assim: ");
        for(int a=0; a<lista.length; a++){
            System.out.println("Funcionário: "+(a+1));
            lista[a].mostrarPagComAumento();
    }
}
}
    
        
    
    
