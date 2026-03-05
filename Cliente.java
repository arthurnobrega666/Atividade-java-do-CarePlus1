public class Cliente {

    private String nome;
    private String cpf;
    private String telefone;
    private String email;

    // construtor padrão
    public Cliente() {

    }

    // parametros
    public Cliente(String nome, String cpf, String telefone, String email) {

        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;

    }

    // metodos

    public void cadastrarCliente() {

        System.out.println("cadastrarCliente");

    }

    public void confirmarPresenca() {

        System.out.println("confirmarPresenca");

    }

}