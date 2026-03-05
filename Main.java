public class Main {

    public static void main(String[] args) {

        Cliente cliente = new Cliente();
        cliente.cadastrarCliente();

        Agendamento agendamento = new Agendamento();
        agendamento.criarAgendamento();

        Notificacao notificacao = new Notificacao();
        notificacao.enviarEmail();

        Servico servico = new Servico();
        servico.cadastrarServico();

    }

}