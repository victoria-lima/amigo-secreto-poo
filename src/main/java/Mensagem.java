public abstract class Mensagem {
    private String texto;
    private String emailExibicao;
    private boolean anonima;

    public Mensagem(String texto, String emailExibicao, boolean anonima) {
        this.texto = texto;
        this.emailExibicao = emailExibicao;
        this.anonima = anonima;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public String getEmailExibicao() {
        return emailExibicao;
    }

    public void setEmailExibicao(String emailExibicao) {
        this.emailExibicao = emailExibicao;
    }

    public boolean ehAnonima() {
        return anonima;
    }

    public void setAnonima(boolean anonima) {
        this.anonima = anonima;
    }

    public abstract String getTextoCompletoAExibir();
}