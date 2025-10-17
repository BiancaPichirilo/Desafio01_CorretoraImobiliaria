package br.com.corretora;

public class Casa extends Imovel {

    public Casa(String endereco, int numero, Proprietario proprietario) {
        super(endereco, numero, proprietario);
    }

    @Override
    public String estaAlugado() {
        if (alugado) {
            return "A casa está alugada.";
        } else {
            return "A casa está disponível.";
        }
    }
}
