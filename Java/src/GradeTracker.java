import java.util.ArrayList;
import java.util.Scanner;

public class GradeTracker {
    public static void main(String[] args) {
        ArrayList<Aluno> listaAlunos = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== CodeAlpha: Student Grade Tracker ===");
        
        while (true) {
            System.out.print("\nDigite o nome do aluno (ou 'sair' para finalizar): ");
            String nome = scanner.nextLine();
            
            if (nome.equalsIgnoreCase("sair")) {
                break;
            }
            
            double nota = -1;
            while (nota < 0 || nota > 10) {
                System.out.print("Digite a nota de " + nome + " (0 a 10): ");
                try {
                    nota = Double.parseDouble(scanner.nextLine());
                    if (nota < 0 || nota > 10) {
                        System.out.println("Nota inválida! Insira um valor entre 0 e 10.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Por favor, insira um número válido para a nota.");
                }
            }
            
            // Adiciona o aluno na lista dinâmica
            listaAlunos.add(new Aluno(nome, nota));
        }
        
        // Verifica se algum aluno foi inserido antes de gerar o relatório
        if (listaAlunos.isEmpty()) {
            System.out.println("\nNenhum aluno foi registrado.");
        } else {
            exibirRelatorio(listaAlunos);
        }
        
        scanner.close();
        System.out.println("\nSistema encerrado. Boa sorte no estágio da CodeAlpha!");
    }
    
    private static void exibirRelatorio(ArrayList<Aluno> alunos) {
        double soma = 0;
        double maiorNota = alunos.get(0).getNota();
        double menorNota = alunos.get(0).getNota();
        String alunoMaior = alunos.get(0).getNome();
        String alunoMenor = alunos.get(0).getNome();
        
        System.out.println("\n========================================");
        System.out.println("           RELATÓRIO DE NOTAS           ");
        System.out.println("========================================");
        System.out.printf("%-20s | %-10s\n", "Nome do Aluno", "Nota");
        System.out.println("----------------------------------------");
        
        for (Aluno aluno : alunos) {
            System.out.printf("%-20s | %-10.2f\n", aluno.getNome(), aluno.getNota());
            soma += aluno.getNota();
            
            if (aluno.getNota() > maiorNota) {
                maiorNota = aluno.getNota();
                alunoMaior = aluno.getNome();
            }
            
            if (aluno.getNota() < menorNota) {
                menorNota = aluno.getNota();
                alunoMenor = aluno.getNome();
            }
        }
        
        double media = soma / alunos.size();
        
        System.out.println("----------------------------------------");
        System.out.printf("Média Geral da Turma: %.2f\n", media);
        System.out.printf("Maior Nota: %.2f (%s)\n", maiorNota, alunoMaior);
        System.out.printf("Menor Nota: %.2f (%s)\n", menorNota, alunoMenor);
        System.out.println("========================================");
    }
}
