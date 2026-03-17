public class Musica {
    String titulo, artista;
    int anoLancamento,numAvaliacoes;
    double avaliacao;
    double somaDasAvaliacoes;


    void exibeFichaTecnica() {
        System.out.println("Título: " + titulo);
        System.out.println("Artista: " + artista);
        System.out.println("Ano de Lançamento: " + anoLancamento);
        
    }
    void avalie(double nota) {
        avaliacao = somaDasAvaliacoes += nota;
        numAvaliacoes++;
    }
    double pegaMedia() {
        return somaDasAvaliacoes / numAvaliacoes;
    }
}
