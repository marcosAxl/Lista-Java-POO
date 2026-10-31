package lista5;

public class Q3 {
    public static void main(String[] args) {
        Smartphone smartphone = new Smartphone();

        smartphone.ligar();
        smartphone.atender();
        smartphone.exibirPagina();
        smartphone.adicionarNovaAba();
        smartphone.tocar();
        smartphone.pausar();
    }
}

interface AparelhoTelefonico {
    void ligar();
    void atender();
}

interface NavegadorInternet {
    void exibirPagina();
    void adicionarNovaAba();
}

interface ReprodutorMusical {
    void tocar();
    void pausar();
}

class Smartphone implements AparelhoTelefonico, NavegadorInternet, ReprodutorMusical {

    @Override
    public void ligar() {
        System.out.println("Smartphone: ligando para o contato...");
    }

    @Override
    public void atender() {
        System.out.println("Smartphone: chamada atendida.");
    }

    @Override
    public void exibirPagina() {
        System.out.println("Smartphone: exibindo a pagina no navegador.");
    }

    @Override
    public void adicionarNovaAba() {
        System.out.println("Smartphone: nova aba adicionada.");
    }

    @Override
    public void tocar() {
        System.out.println("Smartphone: tocando musica.");
    }

    @Override
    public void pausar() {
        System.out.println("Smartphone: musica pausada.");
    }
}

