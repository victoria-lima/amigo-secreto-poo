public class MensagemParaTodos extends Mensagem {

    public MensagemParaTodos(String texto, String emailExibicao, boolean anonima) {
        super(texto, emailExibicao, anonima);
    }

    @Override
    public String getTextoCompletoAExibir() {
        if (ehAnonima()) {
            return "Mensagem para todos. Texto: " + getTexto();
        } else {
            return "Mensagem de " + getEmailExibicao() + " para todos. Texto: " + getTexto();
        }
    }
}