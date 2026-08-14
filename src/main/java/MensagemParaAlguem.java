public class MensagemParaAlguem extends Mensagem {
    private String emailDestinatario;

    public MensagemParaAlguem(String texto, String emailExibicao, String emailDestinatario, boolean anonima) {
        super(texto, emailExibicao, anonima);
        this.emailDestinatario = emailDestinatario;
    }

    public String getEmailDestinatario() {
        return emailDestinatario;
    }

    public void setEmailDestinatario(String emailDestinatario) {
        this.emailDestinatario = emailDestinatario;
    }

    @Override
    public String getTextoCompletoAExibir() {
        if (ehAnonima()) {
            return "Mensagem para " + emailDestinatario + ". Texto: " + getTexto();
        } else {
            return "Mensagem de: " + getEmailExibicao() + " para " + emailDestinatario + ". Texto: " + getTexto();
        }
    }
}