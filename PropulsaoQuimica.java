// Herda de SistemaPropulsao. Muito empuxo, mas consome muito combustivel.
public class PropulsaoQuimica extends SistemaPropulsao {

    private String tipoCombustivel;
    private double consumoPorSegundo;   // kg/s

    public PropulsaoQuimica(String nome, double empuxoMaximo,
                            String tipoCombustivel, double consumoPorSegundo) {
        super(nome, empuxoMaximo);      // chama o construtor da classe mae
        this.tipoCombustivel = tipoCombustivel;
        this.consumoPorSegundo = consumoPorSegundo;
    }

    @Override
    public void acelerar(double potencia) {
        if (super.definirPotencia(potencia)) {   // usa super() para validar
            System.out.println("[QUIMICA] Queima de " + tipoCombustivel
                    + " a " + potencia + "% -> empuxo de "
                    + String.format("%.1f", calcularEmpuxo()) + " kN.");
            System.out.println("   Consumo estimado: "
                    + String.format("%.2f", consumoPorSegundo * (potencia / 100)) + " kg/s.");
        }
    }

    @Override
    public double calcularEmpuxo() {
        return empuxoMaximo * (potenciaAtual / 100.0);
    }

    @Override
    public String getTipo() {
        return "Propulsao Quimica (" + tipoCombustivel + ")";
    }
}
