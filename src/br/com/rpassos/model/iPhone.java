package br.com.rpassos.model;

public class iPhone implements ReprodutorMusical, NavegadorInternet, AparelhoTelefonico {

    public void tocar() {
        System.out.println("Tocando música...");
    }


    public void pausar() {
        System.out.println("Pausando música...");
    }

    public void selecionarMusica(String musica) {
        System.out.println(musica + " está tocando agora.");
    }

    private int abas;

    public void adicionarNovaAba() {
        abas += 1;
        var palavraAba = abas <= 1 ? "aba aberta" : "abas abertas";
        System.out.println("Nova aba criada " + abas + " " + palavraAba+ " agora.");
    }

    public void exibirPagina(String url) {
        System.out.println("Abrindo página: " + url);
    }

    public void atualizarPagina() {
        System.out.println("Pagina atualizada com sucesso.");
    }


    public void iniciarCorreioVoz() {
        System.out.println("Após o sinal, diga seu nome e a cidade de onde está falando...PIIIII");
    }

    public void ligar(String numero) {
        System.out.println("Ligando para " + numero);
    }

    public void atender() {
        System.out.println("Atendendo chamada...");
    }

    public static void Menu(){
        System.out.println("\nSeja bem vindo ao seu iPhone");

        System.out.println("\n\n****** REPRODUTOR DE MÚSICA ******");
        System.out.println("1 - Tocar música");
        System.out.println("2 - Pausa música");
        System.out.println("3 - Selecionar música");
        System.out.println("\n\n****** NAVEGADOR ******");
        System.out.println("4 - Adicionar nova aba");
        System.out.println("5 - Exibir página");
        System.out.println("6 - Atualizar página");
        System.out.println("\n\n****** CHAMADAS ******");
        System.out.println("7 - Ligar");
        System.out.println("8 - Atender");
        System.out.println("9 - Iniciar correio de voz");
        System.out.println("0 - Sair");
        System.out.print("\nSelecione uma opção: ");
    }
}
