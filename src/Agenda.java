import java.util.HashMap;
import java.util.Scanner;

public class Agenda {
    public static void main(String[] args) {
        // HashMap<String, String>. chave é o nome, valor é o telefone
        // diferente do ArrayList que usa índices, o HashMap usa chaves para acessar os valores
        HashMap<String, String> agenda = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        // Inicia o programa chamando o menu principal
        menu(agenda, sc);
    }

    // Método que adiciona um novo contato à agenda
    public static void adicionarContato(HashMap<String, String> agenda, Scanner sc) {

        // Lê o nome do contato
        System.out.print("Digite o nome do contato: ");
        String nome = sc.nextLine();

        // Lê o número do contato
        System.out.print("Digite o número do contato: ");
        String numero = sc.nextLine();

        // put() adiciona o par chave-valor no HashMap
        // se a chave já existir, o valor antigo é substituído pelo novo
        // toLowerCase() converte o nome para minúscula. evita duplicatas como "Israel" e "israel"
        // trim() remove espaços extras no início e no final do nome
        agenda.put(nome.toLowerCase().trim(), numero);
        System.out.println("Contato adicionado com sucesso!");
    }

    // Método que busca um contato pelo nome e exibe o telefone
    public static void buscarContatos(HashMap<String, String> agenda, Scanner sc) {

        System.out.print("Digite o nome do contato: ");
        // toLowerCase().trim() garante que a busca funcione independente de maiúsculas ou espaços
        // ex: "Israel", "israel", " israel " vão encontrar o mesmo contato
        String nome = sc.nextLine().toLowerCase().trim();

        // containsKey() verifica se a chave (nome) existe no HashMap
        // retorna true se existir, false se não existir
        if (agenda.containsKey(nome)) {
            // get() busca e retorna o valor (telefone) associado à chave (nome)
            System.out.println("Contato encontrado!");
            System.out.println("Nome: " + nome);
            System.out.println("Telefone: " + agenda.get(nome));
        } else {
            System.out.println("Contato não encontrado!");
        }
    }

    // Método que remove um contato da agenda após confirmação do usuário
    public static void removerContato(HashMap<String, String> agenda, Scanner sc) {

        System.out.print("Digite o nome do contato que deseja remover: ");
        // toLowerCase().trim() garante consistência na busca pelo contato
        String contato = sc.nextLine().toLowerCase().trim();

        // Verifica se o contato existe antes de tentar remover
        // evita tentar remover algo que não existe
        if (agenda.containsKey(contato)) {

            // Pede confirmação antes de remover. boa prática para ações destrutivas
            System.out.print("Tem certeza que deseja remover " + contato + "?(s/n): ");
            // toLowerCase().trim() garante que "S", "s", " s " funcionem igualmente
            String opcaoRemoverTarefa = sc.next().toLowerCase().trim();

            if (opcaoRemoverTarefa.equals("s")) {
                // remove() apaga o par chave-valor do HashMap permanentemente
                agenda.remove(contato);
                System.out.println("Contato removido com sucesso!");
            } else if (opcaoRemoverTarefa.equals("n")) {
                // usuário cancelou a remoção
                System.out.println("Remoção cancelada!");
            } else {
                // usuário digitou uma opção que não é s nem n
                System.out.println("Opção inválida!");
            }
        } else {
            // contato não foi encontrado no HashMap
            System.out.println("Contato inexistente!");
        }
    }

    // Método principal que exibe o menu e processa as opções em loop
    public static void menu(HashMap<String, String> agenda, Scanner sc) {

        // while(true) mantém o menu rodando continuamente
        // o programa só encerra quando o usuário escolher a opção 5 (return)
        while (true) {

            // Exibe as opções disponíveis no menu
            System.out.println("\n---- Menu ----");
            System.out.println("1 . Criar contato");
            System.out.println("2 . Buscar contato");
            System.out.println("3 . Remover contato");
            System.out.println("4 . Listar contatos");
            System.out.println("5 . Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = sc.nextInt();
            // sc.nextLine() consome o Enter sobrando após o nextInt()
            // sem isso o próximo sc.nextLine() leria uma String vazia
            sc.nextLine();

            switch (opcao) {
                case 1:
                    // chama o método de adicionar contato
                    adicionarContato(agenda, sc);
                    break;

                case 2:
                    // isEmpty() retorna true se o HashMap não tiver nenhum elemento
                    // evita tentar buscar em uma agenda vazia
                    if (agenda.isEmpty()) {
                        System.out.println("A agenda está vazia!");
                        break;
                    }
                    buscarContatos(agenda, sc);
                    break;

                case 3:
                    // verifica se há contatos antes de tentar remover
                    if (agenda.isEmpty()) {
                        System.out.println("A agenda está vazia!");
                        break;
                    }
                    removerContato(agenda, sc);
                    break;

                case 4:
                    // verifica se há contatos antes de listar
                    if (agenda.isEmpty()) {
                        System.out.println("A agenda está vazia!");
                        break;
                    }
                    // keySet() retorna um conjunto com todas as chaves do HashMap
                    // para cada chave (nome), get() busca o valor correspondente (telefone)
                    System.out.println("\n---- Contatos ----");
                    for (String nomeContato : agenda.keySet()) {
                        System.out.println("Nome: " + nomeContato + " | Telefone: " + agenda.get(nomeContato));
                    }
                    break;

                case 5:
                    // fecha o Scanner liberando recursos do sistema
                    sc.close();
                    System.out.println("Fechando o programa, obrigado por testar!");
                    // return encerra o método menu e consequentemente o programa inteiro
                    return;

                default:
                    // opção digitada não existe no menu
                    System.out.println("Opção inválida, tente novamente!");
            }
        }
    }
}