// INTERFACE: contrato que todo sensor deve cumprir.
public interface Sensor {

    double lerValor();                 // le o valor (simulado)
    boolean verificarFuncionamento();  // diz se esta funcionando
    String retornarTipo();             // tipo do sensor
    double getLimiteAlerta();
    void setLimiteAlerta(double limite);
    boolean acimaDoLimite();           // ultima leitura passou do limite?
    String getUnidade();
}
