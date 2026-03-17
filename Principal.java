public class Principal {
    
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa();
        p1.falar();

        Calculadora calc = new Calculadora();
        System.out.println(calc.dobro(5));

        Musica m1 = new Musica();
        m1.titulo = "Bohemian Rhapsody";
        m1.artista = "Queen";
        m1.anoLancamento = 1975;
        m1.exibeFichaTecnica();

        m1.avalie(9.0);
        m1.avalie(10);
        m1.avalie(7);

        double media = m1.pegaMedia();
        System.out.println("Média das avaliações: " + media);
    }
}
