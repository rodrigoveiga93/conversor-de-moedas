package io.github.rodrigoveiga93.conversordemoedas.principal;

import io.github.rodrigoveiga93.conversordemoedas.model.Moeda;
import io.github.rodrigoveiga93.conversordemoedas.service.ConsultaMoeda;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        ConsultaMoeda consultaMoeda = new ConsultaMoeda();
        int opcao = 0;

        System.out.println("Bem-vindo(a) ao Conversor de Moedas!");

        while (opcao != 7) {
            String menu = """
                    *****************************************************
                    Selecione uma opção de conversão:
                    1) USD (Dólar Americano) -> BRL (Real Brasileiro)
                    2) BRL (Real Brasileiro) -> USD (Dólar Americano)
                    3) EUR (Euro) -> BRL (Real Brasileiro)
                    4) BRL (Real Brasileiro) -> EUR (Euro)
                    5) GBP (Libra Esterlina) -> BRL (Real Brasileiro)
                    6) BRL (Real Brasileiro) -> GBP (Libra Esterlina)
                    7) Sair
                    *****************************************************
                    Escolha uma opção válida:
                    """;

            System.out.print(menu);

            try {
                opcao = leitura.nextInt();

                if (opcao == 7) {
                    System.out.println("Saindo do Conversor de Moedas. Até logo!");
                    break;
                }

                if (opcao < 1 || opcao > 7) {
                    System.out.println("Opção inválida. Tente novamente.\n");
                    continue;
                }

                System.out.print("Digite o valor que deseja converter: ");
                double valorParaConverter = leitura.nextDouble();

                String moedaBase = "";
                String moedaAlvo = "";

                switch (opcao) {
                    case 1 -> { moedaBase = "USD"; moedaAlvo = "BRL"; }
                    case 2 -> { moedaBase = "BRL"; moedaAlvo = "USD"; }
                    case 3 -> { moedaBase = "EUR"; moedaAlvo = "BRL"; }
                    case 4 -> { moedaBase = "BRL"; moedaAlvo = "EUR"; }
                    case 5 -> { moedaBase = "GBP"; moedaAlvo = "BRL"; }
                    case 6 -> { moedaBase = "BRL"; moedaAlvo = "GBP"; }
                }

                Moeda resultadoAPI = consultaMoeda.realizarConversao(moedaBase, moedaAlvo, valorParaConverter);

                System.out.println("\n--- RESULTADO ---");
                System.out.printf("Taxa de conversão atual: 1 %s = %.4f %s%n", resultadoAPI.base_code(), resultadoAPI.conversion_rate(), resultadoAPI.target_code());
                System.out.printf("Valor convertido: %.2f %s corresponde a %.2f %s%n", valorParaConverter, resultadoAPI.base_code(), resultadoAPI.conversion_result(), resultadoAPI.target_code());
                System.out.println("-----------------\n");

            } catch (InputMismatchException e) {
                System.out.println("\nEntrada inválida! Por favor, digite um número.\n");
                leitura.nextLine(); // Limpa o buffer do scanner
            } catch (RuntimeException e) {
                System.out.println("\nErro: " + e.getMessage() + "\n");
            }
        }
        leitura.close();
    }
}