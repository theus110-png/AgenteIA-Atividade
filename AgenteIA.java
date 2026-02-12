public class AgenteIA {

    // Método principal de processamento
    public void processarPrompt(String prompt) throws FalhaProcessamentoAgenteException {
        if (prompt == null || prompt.isEmpty()) {
            throw new FalhaProcessamentoAgenteException("O prompt não pode estar vazio.");
        }
        if (prompt.length() > 100) {
            throw new FalhaProcessamentoAgenteException("Prompt muito longo para o modelo atual.");
        }
        System.out.println("Agente processando: " + prompt);
    }

    // Exercício 1: Segurança
    public void verificarSeguranca(String prompt) throws PromptInadequadoException {
        if (prompt != null) {
            String promptLower = prompt.toLowerCase();
            if (promptLower.contains("hackear") || promptLower.contains("roubar")) {
                throw new PromptInadequadoException("Conteúdo violou as diretrizes de segurança.");
            }
        }
    }

    // Exercício 2: Simulação de Timeout
    public void chamarModeloExterno() throws ErroComunicacaoIAException {
        System.out.println("Tentando conectar ao modelo externo...");
        // 30% de chance de falha (Math.random retorna 0.0 a 1.0)
        if (Math.random() > 0.7) {
            throw new ErroComunicacaoIAException("Timeout: O serviço de IA demorou para responder.");
        }
        System.out.println("Conexão bem-sucedida! Resposta recebida.");
    }
}