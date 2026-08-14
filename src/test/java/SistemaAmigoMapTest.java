import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class SistemaAmigoMapTest {

    private SistemaAmigoMap sistema;

    @BeforeEach
    public void setUp() {
        sistema = new SistemaAmigoMap();
    }

    @Test
    public void testCadastraEPesquisaAmigo() throws AmigoInexistenteException {
        sistema.cadastraAmigo("José", "jose@email.com");
        Amigo amigo = sistema.pesquisaAmigo("jose@email.com");
        assertNotNull(amigo);
        assertEquals("José", amigo.getNome());
        assertEquals("jose@email.com", amigo.getEmail());
    }

    @Test
    public void testPesquisaAmigoInexistenteLancaExcecao() {
        assertThrows(AmigoInexistenteException.class, () -> {
            sistema.pesquisaAmigo("inexistente@email.com");
        });
    }

    @Test
    public void testConfiguraEPesquisaAmigoSecreto() throws AmigoInexistenteException, AmigoNaoSorteadoException {
        sistema.cadastraAmigo("José", "jose@email.com");
        sistema.cadastraAmigo("Maria", "maria@email.com");

        sistema.configuraAmigoSecretoDe("jose@email.com", "maria@email.com");
        String amigoSorteado = sistema.pesquisaAmigoSecretoDe("jose@email.com");

        assertEquals("maria@email.com", amigoSorteado);
    }

    @Test
    public void testPesquisaAmigoSecretoNaoSorteadoLancaExcecao() throws AmigoInexistenteException {
        sistema.cadastraAmigo("José", "jose@email.com");

        assertThrows(AmigoNaoSorteadoException.class, () -> {
            sistema.pesquisaAmigoSecretoDe("jose@email.com");
        });
    }

    @Test
    public void testEnviaEPesquisaMensagens() {
        sistema.enviaMensagemParaTodos("Mensagem 1", "jose@email.com", false);
        sistema.enviaMensagemParaAlguem("Mensagem 2", "maria@email.com", "jose@email.com", true);

        List<Mensagem> todas = sistema.pesquisaTodasAsMensagens();
        assertEquals(2, todas.size());

        List<Mensagem> anonimas = sistema.pesquisaMensagensAnonimas();
        assertEquals(1, anonimas.size());
        assertTrue(anonimas.get(0).ehAnonima());
        assertEquals("Mensagem 2", anonimas.get(0).getTexto());
    }
}