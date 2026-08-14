import java.util.List;

public class TestaSistemaAmigo {
    public static void main(String[] args) {
        SistemaAmigo sistema = new SistemaAmigo();

        sistema.cadastraAmigo("José", "jose@email.com");
        sistema.cadastraAmigo("Maria", "maria@email.com");

        try {
            sistema.configuraAmigoSecretoDe("jose@email.com", "maria@email.com");
            sistema.configuraAmigoSecretoDe("maria@email.com", "jose@email.com");
        } catch (AmigoInexistenteException e) {
            System.err.println("Erro ao configurar amigo secreto: " + e.getMessage());
        }

        sistema.enviaMensagemParaAlguem("Olá José!", "maria@email.com", "jose@email.com", true);

        sistema.enviaMensagemParaTodos("Oi pessoal!", "maria@email.com", true);

        List<Mensagem> anonimas = sistema.pesquisaMensagensAnonimas();
        System.out.println("--- Mensagens Anônimas ---");
        for (Mensagem m : anonimas) {
            System.out.println(m.getTextoCompletoAExibir());
        }

        try {
            String amigoDeJose = sistema.pesquisaAmigoSecretoDe("jose@email.com");
            if ("maria@email.com".equalsIgnoreCase(amigoDeJose)) {
                System.out.println("Ok");
            }
        } catch (AmigoInexistenteException | AmigoNaoSorteadoException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }
}