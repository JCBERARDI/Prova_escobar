
public class SistemaLogistica {
    public static void main(String[] args) {
        System.out.println("--- Sistema de Logística (Factory Method) ---");

        RelatorioFactory factoryDiaria = new RelatorioDiarioFactory();
        Relatorio relatorio1 = factoryDiaria.criarRelatorio();
        relatorio1.gerar();

        RelatorioFactory factorySemanal = new RelatorioSemanalFactory();
        Relatorio relatorio2 = factorySemanal.criarRelatorio();
        relatorio2.gerar();

        
    }
}
