
public class AnalisadorDeRisco {
    private CalculoRiscoStrategy estrategia;

    // Permite trocar a estratégia em tempo de execução
    public void setEstrategia(CalculoRiscoStrategy estrategia) {
        this.estrategia = estrategia;
    }

    
    public void analisarPerfil() {
        if (estrategia == null) {
            System.out.println("Por favor, defina uma estratégia de cálculo primeiro.");
            return;
        }
        String resultado = estrategia.calcular();
        System.out.println(resultado);
    }
}
