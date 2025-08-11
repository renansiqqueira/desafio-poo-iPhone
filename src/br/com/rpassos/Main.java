package br.com.rpassos;

import br.com.rpassos.model.iPhone;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        iPhone iphone = new iPhone();

        var opt = -1;
        do {
            iPhone.Menu();
            opt = scanner.nextInt();

            switch (opt) {
                case 1 -> iphone.tocar();
                case 2 -> iphone.pausar();
                case 3 -> {
                    scanner.nextLine();
                    System.out.print("Digite o nome da música: ");
                    iphone.selecionarMusica(scanner.nextLine());
                }
                case 4 -> iphone.adicionarNovaAba();
                case 5 -> {
                    System.out.print("Digite o site: ");
                    iphone.exibirPagina(scanner.next());
                }
                case 6 -> iphone.atualizarPagina();
                case 7 -> {
                    System.out.print("Digite o número: ");
                    iphone.ligar(scanner.next());
                }
                case 8 -> iphone.atender();
                case 9 -> iphone.iniciarCorreioVoz();
            }
        } while (opt != 0);
    }
}
