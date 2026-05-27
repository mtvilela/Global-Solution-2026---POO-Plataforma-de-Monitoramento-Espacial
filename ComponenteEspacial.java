// Classe ABSTRATA: serve de molde e nao pode ser instanciada.
public abstract class ComponenteEspacial {

    protected String id;
    protected String nome;
    protected boolean status;       // true = ligado, false = desligado
    protected double temperatura;   // graus Celsius

    public ComponenteEspacial(String id, String nome) {
        this.id = id;
        this.nome = nome;
        this.status = false;
        this.temperatura = 20.0;
    }

    public void ligar() {
        this.status = true;
        System.out.println("[" + nome + "] foi LIGADO.");
    }

    public void desligar() {
        this.status = false;
        System.out.println("[" + nome + "] foi DESLIGADO.");
    }

    public boolean isLigado() {
        return status;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    // Metodo abstrato: toda subclasse e obrigada a implementar.
    public abstract String executarDiagnostico();
}
