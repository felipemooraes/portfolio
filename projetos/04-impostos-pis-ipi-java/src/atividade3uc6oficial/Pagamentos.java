package atividade3uc6oficial;

import java.util.ArrayList;
import java.util.List;

public class Pagamentos {
    private String nomeEmpresa;
    List<Imposto> listaImpostos = new ArrayList<>();

    public double processarTotal(){
        double total=0;
        for (Imposto imposto : listaImpostos){
          total +=imposto.calcularImposto();
        }
        return total;
    }

    public void adicionarImposto(Imposto imposto){
        this.listaImpostos.add(imposto);
    }

    public void exibirResumo() {
        System.out.println("Resumo de Impostos: " + nomeEmpresa);
        for (Imposto imposto : listaImpostos) {
            System.out.println("Imposto: " + imposto.mostrarDescricao()
                               + " |Valor: R$ " + imposto.calcularImposto());
        }
        System.out.println("Total Geral: R$ " + processarTotal());
    }

    public String getNomeEmpresa() {
        return nomeEmpresa;
    }

    public void setNomeEmpresa(String nomeEmpresa) {
        this.nomeEmpresa = nomeEmpresa;
    }    
}