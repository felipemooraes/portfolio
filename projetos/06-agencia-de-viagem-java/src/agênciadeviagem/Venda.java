
package agênciadeviagem;

public class Venda {
    String nomeCliente;
    String formaPagamento;
    pacoteViagem pacoteviagem;

public String getNomeCliente(){
    return nomeCliente;
}
public String getFormaPagamento(){
    return formaPagamento;
}
public void setNomeCliente(String nomeCliente){
    this.nomeCliente = nomeCliente;
}
public void setFormaPagamento(String formaPagamento){
    this.formaPagamento = formaPagamento;
}
public pacoteViagem getPacoteviagem() {
        return pacoteviagem;
    }

public void setPacoteviagem(pacoteViagem pacoteviagem) {
        this.pacoteviagem = pacoteviagem;
    }
public double converter(double cotacaoDolar, double valorEmDolar){
    double valorReais = valorEmDolar*cotacaoDolar;
    return valorReais;
}

public void mostrarTotal(double valorDolar){
    double totalPacote = pacoteviagem.totalPacote();
    double valorEmReais = converter(valorDolar, totalPacote);
    System.out.println("O valor total em dólar é de "+totalPacote+". E o valor "
            + "total em reais é de "+valorEmReais+".");
}
}

