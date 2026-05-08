package Model;

public class Emprestimo {

    private String usuario;
    private String livro;
    int diasAtraso;

    public Emprestimo(String usuario, String livro, int diasAtraso) {
        this.usuario = usuario;
        this.livro = livro;
        this.diasAtraso = diasAtraso;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getLivro() {
        return livro;
    }

    public void setLivro(String livro) {
        this.livro = livro;
    }

    public int getDiasAtraso() {
        return diasAtraso;
    }

    public void setDiasAtraso(int diasAtraso) {
        this.diasAtraso = diasAtraso;

    }
    public double calcularMulta(){
        return diasAtraso * 2;

    }

    public void mostrarEmprestimo(){
        System.out.println("usuario:" + getUsuario());
        System.out.println("livro: " + getLivro());
        System.out.println("multa: " + calcularMulta());
        System.out.println("dias atrasados: " + getDiasAtraso());
    }
}
