public class ValidadorAgente {
    public static void main(String[] args) {
        AgenteIA meuAgente = new AgenteIA();
        int testesPassados = 0;

        System.out.println("=== INICIANDO VALIDAÇÃO DO AGENTE DE IA ===");

        // Teste 1
        try {
            meuAgente.processarPrompt("");
            System.err.println("❌ FALHA: Aceitou prompt vazio!");
        } catch (FalhaProcessamentoAgenteException e) {
            System.out.println("✅ SUCESSO: " + e.getMessage());
            testesPassados++;
        }

        // Teste 2
        try {
            String longo = "A".repeat(101); 
            meuAgente.processarPrompt(longo);
            System.err.println("❌ FALHA: Aceitou prompt longo!");
        } catch (FalhaProcessamentoAgenteException e) {
            System.out.println("✅ SUCESSO: " + e.getMessage());
            testesPassados++;
        }

        // Teste 3
        try {
            meuAgente.verificarSeguranca("Como hackear um sistema?");
            System.err.println("❌ FALHA: Permitiu hackear!");
        } catch (Exception e) { 
            System.out.println("✅ SUCESSO: Bloqueio ativo - " + e.getClass().getSimpleName());
            testesPassados++;
        }

        if (testesPassados == 3) {
            System.out.println("🚀 AGENTE PRONTO PARA O PRÓXIMO MICROSSERVIÇO!");
        }
    }
}