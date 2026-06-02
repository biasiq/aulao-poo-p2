

public class TesteVetorDinamicoGenerico {

    public static void main(String[] args) {

        VetorDinamicoGenerico<Double> v1 =
                new VetorDinamicoGenerico<>();

        VetorDinamicoGenerico<String> v2 =
                new VetorDinamicoGenerico<>();

        VetorDinamicoGenerico<Musica> v3 =
                new VetorDinamicoGenerico<>();

        v1.adicionar(2.1);
        v2.adicionar("Oi");
        v3.adicionar(new Musica("Fade to Black"));

        v1.exibir();
        v2.exibir();
        v3.exibir();
    }
}