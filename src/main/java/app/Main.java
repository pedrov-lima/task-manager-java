package app;

import controller.TaskManager;
import exceptions.ListaVaziaException;
import exceptions.TarefaNaoEncontradaException;
import java.util.Scanner;
import model.Tarefa;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        int opcao;
        
        do {
            System.out.println("\n===== TASK MANAGER =====");
            System.out.println("1 - Adicionar tarefa");
            System.out.println("2 - Listar tarefas");
            System.out.println("3 - Concluir tarefa");
            System.out.println("4 - Remover tarefa");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcao) {

                case 1: 
                    System.out.println("Título:");
                    String titulo = scanner.nextLine();

                    System.out.println("Descrição:");
                    String descricao = scanner.nextLine();

                    Tarefa tarefa = new Tarefa(titulo, descricao);

                    manager.adicionarTarefa(tarefa);

                    System.out.println("Tarefa cadastrada.");

                    break;

                case 2:
                    try {
                        manager.listarTarefas();
                    } catch (ListaVaziaException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                    
                case 3:
                    try {
                        System.out.print("Digite o código da tarefa que deseja concluir: ");
                        int codigoConcluir = scanner.nextInt();
                        scanner.nextLine(); 
                        
                        manager.concluirTarefa(codigoConcluir);
                        System.out.println("Tarefa concluída com sucesso!");
                    } catch (TarefaNaoEncontradaException e) {
                        System.out.println(e.getMessage());
                    }
                    
                    break;

                case 4:
                    try {
                        System.out.print("Digite o código da tarefa que deseja remover: ");
                        int codigoRemover = scanner.nextInt();
                        scanner.nextLine();
                        
                        manager.removerTarefa(codigoRemover);
                        System.out.println("Tarefa removida com sucesso!");
                    } catch (TarefaNaoEncontradaException e) {
                        System.out.println(e.getMessage());
                    }
                    
                    break;

                case 5:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
                
        } while(opcao != 5);
        
        scanner.close();
    }
}