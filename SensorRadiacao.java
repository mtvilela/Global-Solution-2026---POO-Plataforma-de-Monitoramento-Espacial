import java.util.Random;

// Herda de ComponenteEspacial e implementa a interface Sensor.
public class SensorRadiacao extends ComponenteEspacial implements Sensor {

    private double limiteAlerta;    // mSv
    private double ultimoValor;
    private final Random random = new Random();

    public SensorRadiacao(String id, String nome) {
        super(id, nome);
        this.limiteAlerta = 500.0;
        this.ultimoValor = 10.0;
    }

    @Override
    public double lerValor() {
        this.ultimoValor = random.nextDouble() * 1000; // entre 0 e 1000 mSv
        return this.ultimoValor;
    }

    @Override
    public boolean verificarFuncionamento() {
        return isLigado();
    }

    @Override
    public String retornarTipo() {
        return "Radiacao";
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
            System.out.println("Limite invalido para radiacao (deve ser > 0).");
        }
    }

    @Override
    public boolean acimaDoLimite() {
        return ultimoValor > limiteAlerta;
    }

    @Override
    public String getUnidade() {
        return "mSv";
    }

    @Override
    public String executarDiagnostico() {
        return "Sensor de Radiacao [" + id + "] | "
                + (isLigado() ? "ONLINE" : "OFFLINE")
                + " | ultima leitura: " + String.format("%.1f", ultimoValor) + " mSv"
                + " | limite: " + limiteAlerta + " mSv";
    }
}
