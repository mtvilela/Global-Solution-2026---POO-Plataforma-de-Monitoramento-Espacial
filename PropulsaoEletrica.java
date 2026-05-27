// Herda de SistemaPropulsao. Pouco empuxo, mas muito eficiente.
public class PropulsaoEletrica extends SistemaPropulsao {

    private double potenciaPaineisSolares;  // kW
    private double eficiencia;              // 0.0 a 1.0

    public PropulsaoEletrica(String nome, double empuxoMaximo,
                             double potenciaPaineisSolares, double eficiencia) {
        super(nome, empuxoMaximo);      // chama o construtor da classe mae
        this.potenciaPaineisSolares = potenciaPaineisSolares;
        this.eficiencia = eficiencia;
    }

    @Override
    public void acelerar(double potencia) {
        if (super.definirPotencia(potencia)) {   // usa super() para validar
            System.out.println("[ELETRICA] Acelerando ions a " + potencia
                    + "% usando " + potenciaPaineisSolares + " kW dos paineis solares.");
            System.out.println("   Empuxo gerado: "
                    + String.format("%.2f", calcularEmpuxo()) + " kN"
                    + " (eficiencia de " + (int) (eficiencia * 100) + "%).");
        }
    }

    @Override
    public double calcularEmpuxo() {
        return empuxoMaximo * (potenciaAtual / 100.0) * eficiencia;
    }

    @Override
    public String getTipo() {
        return "Propulsao Eletrica (ions)";
    }
}
