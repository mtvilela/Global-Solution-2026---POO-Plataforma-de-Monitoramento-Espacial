import java.util.Random;

// Herda de ComponenteEspacial (classe abstrata) e implementa a interface Sensor.
public class SensorTemperatura extends ComponenteEspacial implements Sensor {

    private double limiteAlerta;
    private double ultimoValor;
    private final Random random = new Random();

    public SensorTemperatura(String id, String nome) {
        super(id, nome);            // chama o construtor da classe mae
        this.limiteAlerta = 80.0;
        this.ultimoValor = 20.0;
    }

    @Override
    public double lerValor() {
        this.ultimoValor = -50 + (random.nextDouble() * 200); // entre -50 e 150 C
        this.temperatura = this.ultimoValor;
        return this.ultimoValor;
    }

    @Override
    public boolean verificarFuncionamento() {
        return isLigado();
    }

    @Override
    public String retornarTipo() {
        return "Temperatura";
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
            System.out.println("Limite invalido para temperatura (deve ser > 0).");
        }
    }

    @Override
    public boolean acimaDoLimite() {
        return ultimoValor > limiteAlerta;
    }

    @Override
    public String getUnidade() {
        return "C";
    }

    @Override
    public String executarDiagnostico() {
        return "Sensor de Temperatura [" + id + "] | "
                + (isLigado() ? "ONLINE" : "OFFLINE")
                + " | ultima leitura: " + String.format("%.1f", ultimoValor) + " C"
                + " | limite: " + limiteAlerta + " C";
    }
}
