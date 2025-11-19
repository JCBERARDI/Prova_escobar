
public class PlataformaInvestimentos {
    public static void main(String[] args) {
        System.out.println("--- Plataforma de Investimentos (Strategy) ---");

        AnalisadorDeRisco analisador = new AnalisadorDeRisco();

        System.out.println("Analisando Cliente A:");
        analisador.setEstrategia(new CalculoRiscoAgressivo());
        analisador.analisarPerfil();

        System.out.println("\nAnalisando Cliente B:");
        analisador.setEstrategia(new CalculoRiscoModerado());
        analisador.analisarPerfil();

    
    }
}
