public class Notificacao {

    private String tipo;
    private String mensagem;
    private String dataEnvio;

    // construtor padrão
    public Notificacao() {

    }

    //parâmetros
    public Notificacao(String tipo, String mensagem, String dataEnvio) {

        this.tipo = tipo;
        this.mensagem = mensagem;
        this.dataEnvio = dataEnvio;

    }

    // metodos

    public void enviarEmail() {

        System.out.println("enviarEmail");

    }

    public void enviarSMS() {

        System.out.println("enviarSMS");

    }

}