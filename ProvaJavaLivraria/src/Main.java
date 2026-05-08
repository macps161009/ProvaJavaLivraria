
import Model.Livro;
import Model.Multa;
import Model.Usuario;

public class Main {
    public static void main(String[] args) {

        Usuario usuario = new Usuario("marcos","marcos4569021.com");
        usuario.mostrarUsuario();
        Livro livro = new Livro("forza","kauan",12.00);
        livro.mostrarLivro();
        Multa multa = new Multa(80,2);
        multa.mostrarDados();






    }
}