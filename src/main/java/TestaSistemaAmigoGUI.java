import javax.swing.JOptionPane;

public class TestaSistemaAmigoGUI {
    public static void main(String[] args) {
        // a) Inicialize a variável do tipo SistemaAmigo
        SistemaAmigo sistema = new SistemaAmigo();

        String qtdStr = JOptionPane.showInputDialog("Digite a quantidade total de amigos:");
        if (qtdStr == null) return;
        int quantidade = Integer.parseInt(qtdStr);

        for (int i = 0; i < quantidade; i++) {
            String nome = JOptionPane.showInputDialog("Nome do amigo " + (i + 1) + ":");
            String email = JOptionPane.showInputDialog("E-mail de " + nome + ":");
            sistema.cadastraAmigo(nome, email);
        }
        for (int i = 0; i < quantidade; i++) {
            String emailPessoa = JOptionPane.showInputDialog("Digite o e-mail do participante:");
            String emailSorteado = JOptionPane.showInputDialog("Digite o e-mail do amigo sorteado para " + emailPessoa + ":");
            try {
                sistema.configuraAmigoSecretoDe(emailPessoa, emailSorteado);
            } catch (AmigoInexistenteException e) {
                JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage());
            }
        }
        String remetente = JOptionPane.showInputDialog("E-mail do remetente da mensagem para todos:");
        String texto = JOptionPane.showInputDialog("Texto da mensagem:");
        int opAnonima = JOptionPane.showConfirmDialog(null, "A mensagem é anônima?", "Opção", JOptionPane.YES_NO_OPTION);
        boolean anonima = (opAnonima == JOptionPane.YES_OPTION);

        sistema.enviaMensagemParaTodos(texto, remetente, anonima);

        JOptionPane.showMessageDialog(null, "Mensagem enviada com sucesso!");
    }
}