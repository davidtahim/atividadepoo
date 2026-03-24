public class Principal {
    
    public static void main(String[] args) {
  /*      Pessoa p1 = new Pessoa();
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
 */  
        ContaBancaria conta1 = new ContaBancaria();
        conta1.setNumeroConta(12345);
        conta1.setSaldo(1000.0);
        conta1.titular = "João Silva";
        System.out.println("Número da conta: " + conta1.getNumeroConta());
        System.out.println("Titular: " + conta1.titular);
        System.out.println("Saldo: " + conta1.getSaldo());
    }
        
}