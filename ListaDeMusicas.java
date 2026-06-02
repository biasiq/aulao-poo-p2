
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.JOptionPane;

public class ListaDeMusicas {

    public static void main(String[] args) {

        List<Musica> musicas = new ArrayList<>();

        int opcao;

        do {

            opcao = Integer.parseInt(
                JOptionPane.showInputDialog(
                    "0-Sair\n" +
                    "1-Inserir música\n" +
                    "2-Avaliar música\n" +
                    "3-Ver lista ordenada\n"
                )
            );

            switch (opcao) {

                case 1:

                    String musicaInserir =
                        JOptionPane.showInputDialog(
                            "Qual o nome da música?"
                        );

                    musicas.add(
                        new Musica(musicaInserir)
                    );

                    JOptionPane.showMessageDialog(
                        null,
                        "Música armazenada com sucesso!"
                    );

                    break;

                case 2:

                    String musicaAvaliar =
                        JOptionPane.showInputDialog(
                            "Qual música deseja avaliar?"
                        );

                    int nota =
                        Integer.parseInt(
                            JOptionPane.showInputDialog(
                                "Qual a nota?"
                            )
                        );

                    for (int i = 0;
                         i < musicas.size();
                         i++) {

                        if (musicas.get(i)
                                .getTitulo()
                                .equals(musicaAvaliar)) {

                            musicas.get(i)
                                   .setAvaliacao(nota);

                            break;
                        }
                    }

                    break;

                case 3:

                    Collections.sort(
                        musicas,
                        Collections.reverseOrder()
                    );

                    JOptionPane.showMessageDialog(
                        null,
                        musicas
                    );

                    break;

                case 0:

                    JOptionPane.showMessageDialog(
                        null,
                        "Até mais"
                    );

                    break;

                default:

                    JOptionPane.showMessageDialog(
                        null,
                        "Opção inválida"
                    );
            }

        } while (opcao != 0);
    }
}