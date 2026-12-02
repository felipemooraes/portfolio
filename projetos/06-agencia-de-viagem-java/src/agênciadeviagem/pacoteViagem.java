
package agênciadeviagem;

public class pacoteViagem {
    private hospedagem Hospedagem;
    private transporte Transporte;
    String destino;
    int quantidadeDias;
    double valoresAdicionais;
    double porcentagemLucro;
    
//MÉTODOS

public pacoteViagem(hospedagem Hospedagem, transporte Transporte) {
        this.Hospedagem = Hospedagem;
        this.Transporte = Transporte;
        // Os outros atributos (destino e quantidadeDias) ficam vazios/zerados por padrão
    }

public pacoteViagem (hospedagem Hospedagem, transporte Transporte, String destino, int quantidadeDias){

    this.Hospedagem = Hospedagem;
    this.Transporte = Transporte;
    this.destino = destino;
    this.quantidadeDias = quantidadeDias;
}

public double calcularTotal(){
    double totalHospedagem = Hospedagem.getValorDiaria()*quantidadeDias;
    return  totalHospedagem;
}

public double valorLucro(double margem, double valor) {
    double valorComLucro = valor + (valor * (margem / 100.0));
    return valorComLucro;
}

public double totalPacote() {
    double totalHospedagem = calcularTotal();
    double custoBase = totalHospedagem + Transporte.getValorTransp() + valoresAdicionais;
    return valorLucro(this.porcentagemLucro, custoBase);
}
//SETTERS AND GETTERS

public double getTotalPacote(){
    double totalPacote = totalPacote();
    return totalPacote;
}
public void setValoresAd(double valoresAdicionais){
    this.valoresAdicionais = valoresAdicionais; 
}
public void setPorcentagemLucro(double porcentagemLucro){
    this.porcentagemLucro = porcentagemLucro;
}
public double getPorcentagemLucro(){
    return porcentagemLucro;
}
public void setDestino(String destino){
    this.destino = destino;
}
public void setQuantidadeDias(int quantidadeDias){
    this.quantidadeDias = quantidadeDias;
}

public double getValoresAd(){
    return valoresAdicionais;
}
public String getDestino(){
    return destino;
}
public int getQuantidadeDias(){
    return quantidadeDias;
}
public double getValorLucro() {
    // 1. Soma os custos base
    double custoBase = calcularTotal() + Transporte.getValorTransp() + valoresAdicionais;
    
    // 2. Calcula apenas o valor da margem (ex: 20% de $1000 = $200)
    return custoBase * (this.porcentagemLucro / 100.0);
}
}
        
        
