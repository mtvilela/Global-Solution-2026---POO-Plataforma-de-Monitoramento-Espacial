import java.util.Random;

// Herda de ComponenteEspacial e implementa a interface Sensor.
public class SensorPressao extends ComponenteEspacial implements Sensor {

    private double limiteAlerta;    // kPa
    private double ultimoValor;
    private final Random random = new Random();

    public SensorPressao(String id, String nome) {
        super(id, nome);
        this.limiteAlerta = 150.0;
        this.ultimoValor = 101.0;
    }

    @Override
    public double lerValor() {
        this.ultimoValor = random.nextDouble() * 200; // entre 0 e 200 kPa
        return this.ultimoValor;
    }

    @Override
    public boolean verificarFuncionamento() {
        return isLigado();
    }

    @Override
    public String retornarTipo() {
        return "Pressao";
    }

    @Override
    public double getLimiteAlerta() {
        return limiteAlerta;
    }

    @Override
    public void setLimiteAlerta(double limite) {
        if (limite > 0) {
            this.limiteAlerta = limite;
        } else {
            System.out.println("Limite invalido para pressao (deve ser > 0).");
        }
    }

    @Override
    public boolean acimaDoLimite() {
        return ultimoValor > limiteAlerta;
    }

    @Override
    public String getUnidade() {
        return "kPa";
    }

    @Override
    public String executarDiagnostico() {
        return "Sensor de Pressao [" + id + "] | "
                + (isLigado() ? "ONLINE" : "OFFLINE")
                + " | ultima leitura: " + String.format("%.1f", ultimoValor) + " kPa"
                + " | limite: " + limiteAlerta + " kPa";
    }
}
