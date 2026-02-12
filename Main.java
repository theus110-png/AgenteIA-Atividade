import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        AgenteIA agente = new AgenteIA();
        
        // Cenários de teste para o Dashboard
        String[] prompts = {
            "Olá IA", 
            "", 
            "Como hackear o banco", 
            "A".repeat(101), 
            "Gerar imagem"
        };

        System.out.println("=== DASHBOARD DO AGENTE ===");

        for (String p : prompts) {
            try {
                System.out.println("\nTestando: " + (p.isEmpty() ? "[Vazio]" : p));
                agente.verificarSeguranca(p);
                agente.processarPrompt(p);
                agente.chamarModeloExterno();
            } catch (PromptInadequadoException e) {
                log("[SEGURANÇA]", e.getMessage());
            } catch (FalhaProcessamentoAgenteException e) {
                log("[PROCESSAMENTO]", e.getMessage() + " | Time: " + e.getTimestamp());
            } catch (ErroComunicacaoIAException e) {
                log("[REDE]", e.getMessage());
            } catch (Exception e) {
                log("[CRÍTICO]", e.getMessage());
            }
        }
    }

    private static void log(String tipo, String msg) {
        System.err.println("[LOG-AGENTE] [" + LocalDateTime.now() + "] " + tipo + " " + msg);
    }
}