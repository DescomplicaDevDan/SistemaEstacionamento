package com.estacionamento.app;

import java.util.Scanner;

import com.estacionamento.manager.Estacionamento;

// Esta classe é o ponto de entrada da aplicação.
public class SistemaEstacionamentoApp {

    public static void main(String[] args) {
        // Inicializa o Scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);
        
        // 1. Instancia o objeto Gerenciador de Estacionamento (POO)
        // Capacidade Máxima: 10 vagas | Tarifa por Hora: R$ 15.00
        Estacionamento gerente = new Estacionamento(10, 15.00);
        int opcao = -1;

        System.out.println("🅿️ Sistema de Estacionamento Iniciado.");

        // Loop principal do menu
        while (opcao != 0) {
            exibirMenu();
            
            // Garantia de que o input é um número inteiro
            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine(); // Consome a quebra de linha
            } else {
                System.out.println("⚠️ Entrada inválida. Digite um número de 0 a 4.");
                scanner.nextLine();
                continue; // Volta para o início do loop
            }

            switch (opcao) {
                case 1:
                    registrarEntrada(scanner, gerente);
                    break;
                case 2:
                    registrarSaida(scanner, gerente);
                    break;
                case 3:
                    gerente.mostrarVagas();
                    break;
                case 4:
                    System.out.println("Relatório completo em desenvolvimento...");
                    break;
                case 0:
                    System.out.println("Encerrando o sistema. Até mais!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
        
        scanner.close(); // Fecha o Scanner para liberar recursos
    }

    // Método auxiliar para exibir o menu
    private static void exibirMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Registrar Entrada de Veículo");
        System.out.println("2. Registrar Saída de Veículo");
        System.out.println("3. Mostrar Vagas Disponíveis");
        System.out.println("4. Gerar Relatório (Em Breve)");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    // Método para ler dados e chamar o darEntrada
    private static void registrarEntrada(Scanner scanner, Estacionamento gerente) {
        System.out.print("Digite a Placa (ex: ABC-1234): ");
        String placa = scanner.nextLine().toUpperCase();
        System.out.print("Digite o Modelo: ");
        String modelo = scanner.nextLine();
        System.out.print("Digite a Cor: ");
        String cor = scanner.nextLine();
        
        gerente.darEntrada(placa, modelo, cor);
    }

    // Método para ler dados e chamar o darSaida
    private static void registrarSaida(Scanner scanner, Estacionamento gerente) {
        System.out.print("Digite a Placa do veículo para saída: ");
        String placa = scanner.nextLine().toUpperCase();
        
        double valor = gerente.darSaida(placa);
        
        if (valor > 0) {
            System.out.printf("✅ SAÍDA REGISTRADA. Valor a Pagar: R$ %.2f\n", valor);
        }
    }
}