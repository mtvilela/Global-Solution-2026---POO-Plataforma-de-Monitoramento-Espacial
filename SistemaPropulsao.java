// Classe ABSTRATA base dos motores (HERANCA).
public abstract class SistemaPropulsao {

    protected String nome;
    protected boolean ligado;
    protected double potenciaAtual;   // 0 a 100 (%)
    protected double empuxoMaximo;    // kN

    public SistemaPropulsao(String nome, double empuxoMaximo) {
        this.nome = nome;
        this.empuxoMaximo = empuxoMaximo;
        this.ligado = false;
        this.potenciaAtual = 0;
    }

    public void ligar() {
        this.ligado = true;
        System.out.println("Motor [" + nome + "] LIGADO.");
    }

    public void desligar() {
        this.ligado = false;
        this.potenciaAtual = 0;
        System.out.println("Motor [" + nome + "] DESLIGADO.");
    }

    // Valida a potencia (0-100). As subclasses chamam via super.definirPotencia(...).
    protected boolean definirPotencia(double potencia) {
        if (!ligado) {
            System.out.println("O motor esta desligado! Ligue antes de acelerar.");
            return false;
        }
        if (potencia < 0 || potencia > 100) {
            System.out.println("Potencia invalida! Use um valor entre 0 e 100.");
            return false;
        }
        this.potenciaAtual = potencia;
        return true;
    }

    public boolean isLigado() {
        return ligado;
    }

    public double getPotenciaAtual() {
        return potenciaAtual;
    }

    public String getNome() {
        return nome;
    }

    // Cada tipo de propulsao implementa do seu jeito:
    public abstract void acelerar(double potencia);
    public abstract double calcularEmpuxo();
    public abstract String getTipo();
}
