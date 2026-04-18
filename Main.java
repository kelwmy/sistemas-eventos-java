import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.File;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Event> eventos = new ArrayList<>();

        // carregar eventos do arquivo
        try {
            File file = new File("events.data");

            if (file.exists()) {
                Scanner leitor = new Scanner(file);

                while (leitor.hasNextLine()) {
                    String linha = leitor.nextLine();
                    String[] partes = linha.split(";");

                    if (partes.length == 5) {
                        String nome = partes[0];
                        String endereco = partes[1];
                        String categoria = partes[2];
                        String horario = partes[3];
                        String descricao = partes[4];

                        Event evento = new Event(nome, endereco, categoria, horario, descricao);
                        eventos.add(evento);
                    }
                }

                leitor.close();
                System.out.println("Eventos carregados do arquivo!");
            }

        } catch (Exception e) {
            System.out.println("Erro ao carregar arquivo.");
        }

        int opcao = -1;

        do {
            System.out.println("\n=== SISTEMA DE EVENTOS ===");
            System.out.println("1 - Cadastrar evento");
            System.out.println("2 - Listar eventos");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            String entrada = sc.nextLine();

            if (entrada.equals("1")) {
                opcao = 1;

                System.out.print("Nome do evento: ");
                String nome = sc.nextLine();

                System.out.print("Endereço: ");
                String endereco = sc.nextLine();

                System.out.print("Categoria: ");
                String categoria = sc.nextLine();

                System.out.print("Horário: ");
                String horario = sc.nextLine();

                System.out.print("Descrição: ");
                String descricao = sc.nextLine();

                Event evento = new Event(nome, endereco, categoria, horario, descricao);
                eventos.add(evento);

                try {
                    FileWriter writer = new FileWriter("events.data", true);
                    writer.write(nome + ";" + endereco + ";" + categoria + ";" + horario + ";" + descricao + "\n");
                    writer.close();
                    System.out.println("Evento salvo no arquivo events.data!");
                } catch (IOException e) {
                    System.out.println("Erro ao salvar arquivo.");
                }

                System.out.println("Evento cadastrado com sucesso!");

            } else if (entrada.equals("2")) {
                opcao = 2;

                if (eventos.isEmpty()) {
                    System.out.println("Nenhum evento cadastrado.");
                } else {
                    System.out.println("\n=== EVENTOS ===");
                    for (int i = 0; i < eventos.size(); i++) {
                        System.out.println((i + 1) + " - " + eventos.get(i));
                    }
                }

            } else if (entrada.equals("0")) {
                opcao = 0;
            } else {
                System.out.println("Opção inválida. Digite 1, 2 ou 0.");
            }

        } while (opcao != 0);

        System.out.println("Programa encerrado.");
        sc.close();
    }
}