import java.util.ArrayList;
import java.util.Scanner;

public class Tarefas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Cria a lista de tarefas — ArrayList cresce e diminui automaticamente
        ArrayList<String> listaTarefas = new ArrayList<>();
        menu(sc, listaTarefas);
    }

    // Método que adiciona tarefas à lista
    public static void adicionarTarefas(Scanner sc, ArrayList<String> listaTarefas) {
        System.out.print("Quantas tarefas você deseja adicionar?: ");
        int quantidade = sc.nextInt();
        sc.nextLine(); // consome o Enter sobrando do nextInt — evita bug de leitura vazia

        for (int i = 0; i < quantidade; i++) {
            System.out.print("Digite o nome da tarefa: ");
            listaTarefas.add(sc.nextLine()); // add() adiciona o elemento no final da lista
        }
    }

    // Método que exibe todas as tarefas da lista
    public static void mostrarTarefas(Scanner sc, ArrayList<String> listaTarefas) {
        for (int i = 0; i < listaTarefas.size(); i++) { // size() retorna o tamanho atual da lista
            System.out.println("Tarefa número " + (i + 1) + ": " + listaTarefas.get(i)); // get(i) pega o elemento na posição i
        }
    }

    // Método que exibe o menu e processa as opções em loop
    public static void menu(Scanner sc, ArrayList<String> listaTarefas) {

        // while(true) mantém o menu rodando até o usuário escolher sair
        while (true) {
            // Exibe as opções do menu principal
            System.out.println("\n---- Menu ----");
            System.out.println("1 - Adicionar tarefas");
            System.out.println("2 - Remover tarefas");
            System.out.println("3 - Listar tarefas");
            System.out.println("0 - Sair");
            System.out.print("Escolha o que fazer: ");
            int opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    sc.nextLine(); // consome o Enter sobrando do nextInt
                    adicionarTarefas(sc, listaTarefas);
                    break;

                case 2:
                    // isEmpty() retorna true se a lista não tiver nenhum elemento
                    if (listaTarefas.isEmpty()) {
                        System.out.println("A lista está vazia!");
                        break;
                    }

                    // Exibe o submenu de remoção
                    System.out.println("\n--- Menu de remoção de tarefas ---");
                    System.out.println("1 - Remover uma tarefa");
                    System.out.println("2 - Remover todas as tarefas");
                    System.out.println("3 - Voltar para o menu principal");
                    System.out.print("Escolha uma opção: ");
                    int opcaoRemocaoTarefas = sc.nextInt();

                    // Switch interno para o menu de remoção
                    switch (opcaoRemocaoTarefas) {
                        case 1:
                            // Mostra as tarefas e remove a escolhida pelo índice
                            System.out.println("Tarefas atuais: ");
                            mostrarTarefas(sc, listaTarefas);
                            System.out.print("Digite o índice da tarefa que deseja remover: ");
                            int indice = sc.nextInt() - 1; // -1 porque o ArrayList começa em 0
                            listaTarefas.remove(indice); // remove() remove o elemento na posição indicada
                            System.out.println("Tarefa removida com sucesso!");
                            break;

                        case 2:
                            // Pede confirmação antes de limpar toda a lista
                            System.out.print("Tem certeza que deseja limpar as tarefas?(s/n): ");
                            // toLowerCase() converte para minúscula, trim() remove espaços extras
                            String opcaoLimparTarefa = sc.next().toLowerCase().trim();

                            if (opcaoLimparTarefa.equals("s")) {
                                listaTarefas.clear(); // clear() remove todos os elementos da lista
                                System.out.println("Lista apagada com sucesso!");
                            } else if (opcaoLimparTarefa.equals("n")) {
                                break;
                            } else {
                                System.out.println("Opção inválida!");
                                break;
                            }
                    }
                    break;

                case 3:
                    // isEmpty() verifica se há tarefas antes de listar
                    if (listaTarefas.isEmpty()) {
                        System.out.println("A lista está vazia!");
                        break;
                    }
                    mostrarTarefas(sc, listaTarefas);
                    break;

                case 0:
                    sc.close();
                    System.out.println("Até logo!");
                    return; // return encerra o método menu e o programa inteiro
            }
        }
    }
}