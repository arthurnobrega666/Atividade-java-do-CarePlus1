public class Agendamento {

    private int idAgendamento;
    private String data;
    private String horario;
    private String status;

    // construtor padrão
    public Agendamento() {

    }

    //parâmetros
    public Agendamento(int idAgendamento, String data, String horario, String status) {

        this.idAgendamento = idAgendamento;
        this.data = data;
        this.horario = horario;
        this.status = status;

    }

    // metodos

    public void criarAgendamento() {

        System.out.println("criarAgendamento");

    }

    public void cancelarAgendamento() {

        System.out.println("cancelarAgendamento");

    }

}