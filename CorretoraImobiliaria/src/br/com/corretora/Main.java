package br.com.corretora;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Imovel> imoveis = new ArrayList<>();
        int opcao;

        do {
        	System.out.println("\n=======================================");
        	System.out.println(" ❤︎ SISTEMA DE ALUGUEL DE IMÓVEIS ❤︎");
        	System.out.println("=======================================");
        	System.out.println("[1] Cadastrar Casa");
        	System.out.println("[2] Cadastrar Apartamento");
        	System.out.println("[3] Deletar Imóvel");
        	System.out.println("[4] Disponibilizar Imóvel ou Alugar Imóvel");
        	System.out.println("[5] Calcular valor do aluguel");
        	System.out.println("[6] Listar todos os imóveis");
        	System.out.println("[0] Sair");
        	System.out.println("---------------------------------------");
        	System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Endereço: ");
                    String end = sc.nextLine();
                    System.out.print("Número: ");
                    int num = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome do proprietário: ");
                    String nome = sc.nextLine();
                    System.out.print("Telefone: ");
                    String tel = sc.nextLine();
                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();

                    Proprietario prop = new Proprietario(nome, tel, cpf);
                    Casa casa = new Casa(end, num, prop);
                    imoveis.add(casa);
                    System.out.println("Casa cadastrada com sucesso!");
                }

                case 2 -> {
                    System.out.print("Endereço: ");
                    String end = sc.nextLine();
                    System.out.print("Número: ");
                    int num = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome do proprietário: ");
                    String nome = sc.nextLine();
                    System.out.print("Telefone: ");
                    String tel = sc.nextLine();
                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();

                    Proprietario prop = new Proprietario(nome, tel, cpf);
                    Apartamento ap = new Apartamento(end, num, prop);
                    imoveis.add(ap);
                    System.out.println("Apartamento cadastrado com sucesso!");
                }

                case 3 -> {
                    System.out.print("Informe o índice do imóvel para deletar: ");
                    int id = sc.nextInt();
                    if (id >= 0 && id < imoveis.size()) {
                        imoveis.remove(id);
                        System.out.println("Imóvel removido com sucesso!");
                    } else {
                        System.out.println("Índice inválido!");
                    }
                }

                case 4 -> {
                    System.out.print("Informe o índice do imóvel: ");
                    int id = sc.nextInt();
                    if (id >= 0 && id < imoveis.size()) {
                        Imovel im = imoveis.get(id);
                        im.setAlugado(!im.getAlugado());
                        System.out.println(im.estaAlugado());
                    } else {
                        System.out.println("Índice inválido!");
                    }
                }

                case 5 -> {
                    System.out.print("Informe o índice do imóvel: ");
                    int id = sc.nextInt();
                    System.out.print("Informe o período em meses: ");
                    int meses = sc.nextInt();

                    if (id >= 0 && id < imoveis.size()) {
                        Imovel im = imoveis.get(id);
                        System.out.println("Valor total do aluguel: R$ " + im.calcularAluguel(meses));
                    } else {
                        System.out.println("Índice inválido!");
                    }
                }

                case 6 -> {
                    if (imoveis.isEmpty()) {
                        System.out.println("Nenhum imóvel cadastrado.");
                    } else {
                        System.out.println("\n================================================ LISTA DE IMÓVEIS ================================================");
                        for (int i = 0; i < imoveis.size(); i++) {
                            Imovel im = imoveis.get(i);
                            String tipo = im.getClass().getSimpleName();
                            String enderecoCompleto = im.getEndereco() + ", " + im.getNumero();
                            String status = im.getAlugado() ? "ALUGADO" : "DISPONÍVEL"; 
                            String contato = im.contatoProprietario();

                            System.out.println(i + " | " + tipo + " | Endereço/Número: " + enderecoCompleto + " | Status: " + status + " | " + contato);
                        }

                        System.out.println("--------------------------------------------------------------------------------------------------------------------");
                    }
                }

                case 0 -> System.out.println("Encerrando o sistema. Obrigado pela preferência!");
                default -> {
                    if (opcao < 0 || opcao > 6)
                        System.out.println("Opção inválida");
                }
            }
        } while (opcao != 0);

        sc.close();
    }
}