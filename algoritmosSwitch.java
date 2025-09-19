import java.util.Scanner;

public class classificacaoFilmes{

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
    
    char letra;
    String mensagem;
    
    System.out.print("Digite a letra correspondente à classificação indicativa do filme (A, E, I, O, U): ");
    letra = scanner.next().toUpperCase().charAt(0);
    
    switch (letra) {
       case 'A':
            mensagem = "Filme para maiores de 18 anos.";
            break;
        case 'E':
            mensagem = "Filme para maiores de 20 anos.";
            break;
        case 'I':
            mensagem = "Filme para crianças de 0 a 6 anos.";
            break;
        case 'O':
            mensagem = "Filme para crianças de 7 a 14 anos.";
            break;
        case 'U':
            mensagem = "Filme para jovens de 15 a 17 anos.";
            break;
        default:
            mensagem = "Classificação inválida.";
            break;
        }
        
        System.out.println(mensagem);
        
        scanner.close();
    }
    
}