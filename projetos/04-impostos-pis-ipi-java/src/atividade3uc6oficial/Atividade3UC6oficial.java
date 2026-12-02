package atividade3uc6oficial;

import java.util.Scanner;

public class Atividade3UC6oficial {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        Pagamentos pag = new Pagamentos();
        String tipoImposto;
        boolean quererContinuar=true;    
       
        System.out.println(" Bem vindo ao cadastro de impostos!");
        System.out.println("Informe o nome da sua empresa: ");
        pag.setNomeEmpresa(entrada.nextLine());
      while(quererContinuar){
        System.out.println("Qual imposto desejas cadastrar? (PIS ou IPI)");
        tipoImposto = entrada.nextLine();        
        if(tipoImposto.equalsIgnoreCase("ipi")){
            IPI ipi = new IPI();
            pag.adicionarImposto(ipi);
            System.out.println("Qual é o valor do produto? ");
            ipi.setValorProduto(entrada.nextDouble());
            entrada.nextLine();
            
            System.out.println("Qual o valor do frete? ");
            ipi.setFrete(entrada.nextDouble());
            entrada.nextLine();
            
            System.out.println("Qual o valor do seguro? ");
            ipi.setSeguro(entrada.nextDouble());
            entrada.nextLine();           

            System.out.println("Houveram despesas adicionais? S/N ");
            String resposta = entrada.nextLine();
           
            if(resposta.equalsIgnoreCase("S")){
                System.out.println("Qual o valor? ");
                ipi.setOutrasDespesas(entrada.nextDouble());
                entrada.nextLine();
            }else{
                System.out.println("Ok, sem cadastro de despesas adicionais!");
            }
            System.out.println("Qual o valor da aliquota?");
            ipi.setValorAliquota(entrada.nextDouble());
            entrada.nextLine();
        }else{
            if(tipoImposto.equalsIgnoreCase("pis")){
                PIS pis = new PIS();
                pag.adicionarImposto(pis);        

                System.out.println("Qual o valor de credito da empresa? ");
                pis.setTotalCredito(entrada.nextDouble());
                entrada.nextLine();
                System.out.println("QUal o valor de debito da empresa? ");
                pis.setTotalDebito(entrada.nextDouble());
                entrada.nextLine();
            }              
                }
        System.out.println("Deseja continuar cadastrando impostos? S/N");
        String resposta = entrada.nextLine();
        if(!resposta.equalsIgnoreCase("S")){
            quererContinuar=false;
        }
    }
          pag.exibirResumo();
      }
}

      

   