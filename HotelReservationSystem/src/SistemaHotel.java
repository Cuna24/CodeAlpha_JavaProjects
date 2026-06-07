import java.util.ArrayList;
import java.util.Scanner;

public class SistemaHotel {
    private static ArrayList<Quarto> hotel = new ArrayList<>();
    private static ArrayList<Reserva> reservasAtivas = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        inicializarQuartos();

        System.out.println("=== CodeAlpha: Hotel Reservation System ===");

        while (true) {
            System.out.println("\n1. Ver Quartos Disponíveis");
            System.out.println("2. Fazer uma Reserva");
            System.out.println("3. Cancelar uma Reserva");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");
            
            int opcao = -1;
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida! Digite um número.");
                continue;
            }

            if (opcao == 4) break;

            switch (opcao) {
                case 1:
                    exibirQuartosDisponiveis();
                    break;
                case 2:
                    realizarReserva(scanner);
                    break;
                case 3:
                    cancelarReserva(scanner);
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }

        scanner.close();
        System.out.println("\nSistema do Hotel encerrado. Rumo à certificação!");
    }

    private static void inicializarQuartos() {
        // Criando alguns quartos de exemplo baseados nas categorias pedidas
        hotel.add(new Quarto(101, "Standard", 150.0));
        hotel.add(new Quarto(102, "Standard", 150.0));
        hotel.add(new Quarto(201, "Deluxe", 280.0));
        hotel.add(new Quarto(202, "Deluxe", 280.0));
        hotel.add(new Quarto(301, "Suite", 500.0));
    }

    private static void exibirQuartosDisponiveis() {
        System.out.println("\n--- QUARTOS DISPONÍVEIS ---");
        System.out.printf("%-10s | %-15s | %-10s\n", "Número", "Categoria", "Preço Diária");
        System.out.println("------------------------------------------");
        for (Quarto q : hotel) {
            if (q.isDisponivel()) {
                System.out.printf("%-10d | %-15s | R$ %-10.2f\n", q.getNumero(), q.getCategoria(), q.getPrecoDiaria());
            }
        }
    }

    private static void realizarReserva(Scanner scanner) {
        System.out.print("\nDigite o nome do hóspede: ");
        String nome = scanner.nextLine();

        exibirQuartosDisponiveis();
        System.out.print("Digite o número do quarto desejado: ");
        int numQuarto;
        try {
            numQuarto = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Número do quarto inválido.");
            return;
        }

        Quarto quartoSelecionado = null;
        for (Quarto q : hotel) {
            if (q.getNumero() == numQuarto && q.isDisponivel()) {
                quartoSelecionado = q;
                break;
            }
        }

        if (quartoSelecionado == null) {
            System.out.println("Quarto não encontrado ou já está ocupado!");
            return;
        }

        System.out.print("Quantas noites pretende ficar? ");
        int noites = Integer.parseInt(scanner.nextLine());

        Reserva novaReserva = new Reserva(nome, quartoSelecionado, noites);
        novaReserva.exibirDetalhes();

        // Simulação de pagamento obrigatória
        System.out.println("Simulando processamento de pagamento...");
        System.out.print("Digite 'PAGAR' para confirmar o pagamento de R$ " + novaReserva.getValorTotal() + ": ");
        String confirmacao = scanner.nextLine();

        if (confirmacao.equalsIgnoreCase("PAGAR")) {
            quartoSelecionado.setDisponivel(false);
            reservasAtivas.add(novaReserva);
            System.out.println("✅ Reserva confirmada com sucesso!");
        } else {
            System.out.println("❌ Pagamento recusado. Reserva cancelada.");
        }
    }

    private static void cancelarReserva(Scanner scanner) {
        System.out.print("\nDigite o nome do hóspede para cancelar a reserva: ");
        String nome = scanner.nextLine();

        Reserva reservaParaRemover = null;
        for (Reserva r : reservasAtivas) {
            if (r.getNomeHospede().equalsIgnoreCase(nome)) {
                reservaParaRemover = r;
                break;
            }
        }

        if (reservaParaRemover != null) {
            reservaParaRemover.getQuarto().setDisponivel(true); // Libera o quarto novamente
            reservasAtivas.remove(reservaParaRemover);
            System.out.println("✅ Reserva de " + nome + " foi cancelada. O estorno será processado.");
        } else {
            System.out.println("❌ Nenhuma reserva ativa encontrada para este nome.");
        }
    }
}
