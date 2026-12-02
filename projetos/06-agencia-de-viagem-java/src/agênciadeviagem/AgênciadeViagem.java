
package agênciadeviagem;
import java.util.Scanner;

public class AgênciadeViagem {
  
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        hospedagem hospedagem1 = new hospedagem();
        transporte transporte1 = new transporte();
        pacoteViagem pacote1 = new pacoteViagem(hospedagem1, transporte1);
        Venda venda1 = new Venda();
        
        System.out.println("---Olá, seja bem vindo ao nosso sistema!---\n\n"); 
        System.out.println("-Primeiramente preciso das informações sobre hospedagem.-");
        System.out.println("Qual o valor da diária? (Somente numerais)");
        hospedagem1.setValorDiaria(entrada.nextDouble());
        entrada.nextLine();
        System.out.println("\nDescreva: (Deixe em branco caso deseje)");
        hospedagem1.setDescricao(entrada.nextLine());
        
        System.out.println("Agora preciso das informações de transporte, por gentileza:");
        System.out.println("Qual será o valor de transporte?");
        transporte1.setValorTransp(entrada.nextDouble());
        entrada.nextLine();
        System.out.println("\nQual será o tipo de transporte?");
        transporte1.setTipoTransp(entrada.nextLine());
        
        System.out.println("\nAgora algumas coisas mais específicas a respeito do pacote desejado:");
        System.out.println("\nQual será o destino dessa viagem?");
        pacote1.setDestino(entrada.nextLine());
        System.out.println("\nAlém disso, qual é a quantidade de dias no destino? ");
        pacote1.setQuantidadeDias(entrada.nextInt());
        entrada.nextLine();
        System.out.println("valores adicionais: ");
        pacote1.setValoresAd(entrada.nextDouble());
        entrada.nextLine();
        
        System.out.println("\nDefina a margem de lucro com a qual a agência irá trabalhar");
        pacote1.setPorcentagemLucro(entrada.nextDouble());
        entrada.nextLine();
        
        //SAIDAS
        
        System.out.println("\nInformações sobre hospedagem:");
        System.out.println("Valor da diária: "+hospedagem1.getValorDiaria());
        System.out.println("Descrição: "+hospedagem1.getDescricao());
        
        System.out.println("\nInformações sobre transporte: ");
        System.out.println("Valor do transporte: "+transporte1.getValorTransp());
        System.out.println("Tipo de transporte: "+transporte1.getTipoTransp());
        
        System.out.println("\nInformações complementares sobre o pacote: ");
        System.out.println("Destino: "+pacote1.getDestino());
        System.out.println("Quantidade de dias: "+pacote1.getQuantidadeDias());
        System.out.println("Valor total do pacote: "+pacote1.getTotalPacote());
        
        //ENTRADAS
        System.out.println("\nPreciso agora das informações de venda: ");
        System.out.println("Qual é o nome do cliente?");
        venda1.setNomeCliente(entrada.nextLine());
        System.out.println("Qual o método de pagamento? \n");
        venda1.setFormaPagamento(entrada.nextLine());
        venda1.setPacoteviagem(pacote1);
        System.out.println("Qual o valor da atual cotação do dólar?");
        double cotacao = entrada.nextDouble();
        
        
        //SAIDAS
        System.out.println("Nome cliente: "+venda1.getNomeCliente());
        System.out.println("Forma de pagamento: "+venda1.getFormaPagamento());
        venda1.mostrarTotal(cotacao);
        System.out.println("O valor de lucro com essa venda em dólares foi de: "+pacote1.getValorLucro());
        
    }
}
