// ENCAPSULAMENTO: atributos privados, validacao e dados protegidos por senha.
public class DadosMissao {

    private String nomeMissao;
    private String coordenadas;        // dado sensivel (protegido por senha)
    private String codigoAcesso;       // a senha da missao
    private double nivelCombustivel;   // 0 a 100 (%)
    private String trajetoria;
    private int numeroTripulantes;

    public DadosMissao(String nomeMissao, String codigoAcesso) {
        this.nomeMissao = nomeMissao;
        this.codigoAcesso = codigoAcesso;
        this.coordenadas = "0.0, 0.0";
        this.nivelCombustivel = 100.0;
        this.trajetoria = "Orbita de estacionamento";
        this.numeroTripulantes = 0;
    }

    private boolean senhaCorreta(String senha) {
        return this.codigoAcesso.equals(senha);
    }

    // Coordenadas: leitura e escrita exigem a senha.
    public String getCoordenadas(String senha) {
        if (senhaCorreta(senha)) {
            return coordenadas;
        }
        return "ACESSO NEGADO: codigo de acesso incorreto.";
    }

    public boolean setCoordenadas(String novasCoordenadas, String senha) {
        if (!senhaCorreta(senha)) {
            System.out.println("ACESSO NEGADO: nao foi possivel alterar as coordenadas.");
            return false;
        }
        if (novasCoordenadas == null || novasCoordenadas.isBlank()) {
            System.out.println("Coordenadas invalidas (vazias).");
            return false;
        }
        this.coordenadas = novasCoordenadas;
        System.out.println("Coordenadas atualizadas com sucesso.");
        return true;
    }

    public boolean alterarCodigoAcesso(String senhaAtual, String novaSenha) {
        if (!senhaCorreta(senhaAtual)) {
            System.out.println("ACESSO NEGADO: codigo atual incorreto.");
            return false;
        }
        if (novaSenha == null || novaSenha.length() < 3) {
            System.out.println("Novo codigo muito curto (minimo 3 caracteres).");
            return false;
        }
        this.codigoAcesso = novaSenha;
        return true;
    }

    public double getNivelCombustivel() {
        return nivelCombustivel;
    }

    // Combustivel: so aceita valores entre 0 e 100.
    public boolean setNivelCombustivel(double nivel) {
        if (nivel < 0 || nivel > 100) {
            System.out.println("Valor invalido! O combustivel deve ficar entre 0 e 100%.");
            return false;
        }
        this.nivelCombustivel = nivel;
        if (combustivelBaixo()) {
            System.out.println(">> ALERTA: combustivel abaixo de 20% (" + nivel + "%)!");
        }
        return true;
    }

    public boolean combustivelBaixo() {
        return nivelCombustivel < 20.0;
    }

    public int getNumeroTripulantes() {
        return numeroTripulantes;
    }

    public boolean setNumeroTripulantes(int tripulantes) {
        if (tripulantes < 0) {
            System.out.println("Valor invalido! Numero de tripulantes nao pode ser negativo.");
            return false;
        }
        this.numeroTripulantes = tripulantes;
        return true;
    }

    public String getNomeMissao() {
        return nomeMissao;
    }

    public void setNomeMissao(String nomeMissao) {
        if (nomeMissao != null && !nomeMissao.isBlank()) {
            this.nomeMissao = nomeMissao;
        }
    }

    public String getTrajetoria() {
        return trajetoria;
    }

    public void setTrajetoria(String trajetoria) {
        if (trajetoria != null && !trajetoria.isBlank()) {
            this.trajetoria = trajetoria;
        } else {
            System.out.println("Trajetoria invalida (vazia).");
        }
    }
}
