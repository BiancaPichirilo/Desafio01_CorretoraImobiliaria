package br.com.corretora;

public class Apartamento extends Imovel {

    public Apartamento(String endereco, int numero, Proprietario proprietario) {
        super(endereco, numero, proprietario);
    }

    @Override
    public String estaAlugado() {
        if (alugado) {
            return "O apartamento de número " + numero + " está alugado.";
        } else {
            return "O apartamento de número " + numero + " está disponível.";
        }
    }
}
