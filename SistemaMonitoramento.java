import java.util.Scanner;


public class SistemaMonitoramento {


    private final Sensor[] sensores;
    private final SistemaPropulsao[] propulsores;
    private final DadosMissao dadosMissao;
    private final Scanner scanner;

    public SistemaMonitoramento() {
        this.scanner = new Scanner(System.in);

        // --- Criação dos sensores
        SensorTemperatura sTemp = new SensorTemperatura("TMP-01", "Sensor Temperatura Casco");
        SensorPressao sPress = new SensorPressao("PRS-01", "Sensor Pressao Cabine");
        SensorRadiacao sRad = new SensorRadiacao("RAD-01", "Sensor Radiacao Externa");
        sTemp.ligar();
        sPress.ligar();
        sRad.ligar();
        this.sensores = new Sensor[] { sTemp, sPress, sRad };

        // --- Criacao dos sistemas de propulsao ---
        this.propulsores = new SistemaPropulsao[] {
            new PropulsaoQuimica("Motor Principal", 7600, "Hidrogenio Liquido", 250.0),
            new PropulsaoEletrica("Motor de Ions", 0.5, 12.0, 0.85)
        };

        // --- Dados da missao (com senha) ---
        this.dadosMissao = new DadosMissao("Missao Artemis-X", "1234");
        this.dadosMissao.setCoordenadas("28.5N, 80.6W", "1234");
        this.dadosMissao.setNumeroTripulantes(4);
    }


    public void iniciar() {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opcao: ");
            System.out.println();
            switch (opcao) {
                case 1 -> verificarSensores();
                case 2 -> controlarPropulsao();
                case 3 -> gerenciarDadosMissao();
                case 4 -> simularAlertas();
                case 5 -> exibirStatusCompleto();
                case 0 -> System.out.println("Encerrando a plataforma. Boa viagem espacial!");
                default -> System.out.println("Opcao invalida. Tente novamente.");
            }
            System.out.println();
        } while (opcao != 0);
    }

    private void exibirMenu() {
        System.out.println("==================================================");
        System.out.println("     PLATAFORMA DE MONITORAMENTO ESPACIAL");
        System.out.println("==================================================");
        System.out.println(" 1 - Verificar sensores");
        System.out.println(" 2 - Controlar propulsao");
        System.out.println(" 3 - Gerenciar dados da missao");
        System.out.println(" 4 - Simular alertas");
        System.out.println(" 5 - Exibir status completo");
        System.out.println(" 0 - Sair");
        System.out.println("--------------------------------------------------");
    }

//Sensores
    private void verificarSensores() {
        System.out.println("----- LEITURA DOS SENSORES -----");
        for (Sensor s : sensores) {
            if (!s.verificarFuncionamento()) {
                System.out.println("[OFFLINE] " + s.retornarTipo() + " nao esta funcionando.");
                continue;
            }
            double valor = s.lerValor();
            System.out.printf("%-12s: %8.1f %-4s (limite: %.1f) -> %s%n",
                    s.retornarTipo(),
                    valor,
                    s.getUnidade(),
                    s.getLimiteAlerta(),
                    classificarLeitura(valor, s.getLimiteAlerta()));
        }
    }

    // Propulsão

    private void controlarPropulsao() {
        System.out.println("----- CONTROLE DE PROPULSAO -----");
        for (int i = 0; i < propulsores.length; i++) {
            System.out.println(" " + (i + 1) + " - " + propulsores[i].getTipo()
                    + " (" + (propulsores[i].isLigado() ? "ligado" : "desligado") + ")");
        }
        int escolha = lerInteiro("Escolha o motor (0 para voltar): ");
        if (escolha < 1 || escolha > propulsores.length) {
            return;
        }
        SistemaPropulsao motor = propulsores[escolha - 1];

        System.out.println("Acoes: 1-Ligar  2-Desligar  3-Acelerar");
        int acao = lerInteiro("Acao: ");
        switch (acao) {
            case 1 -> motor.ligar();
            case 2 -> motor.desligar();
            case 3 -> {
                double pot = lerDouble("Potencia (0-100): ");
                motor.acelerar(pot);  // comportamento diferente para cada tipo
            }
            default -> System.out.println("Acao invalida.");
        }
    }

    // Dados

    private void gerenciarDadosMissao() {
        System.out.println("----- DADOS DA MISSAO -----");
        System.out.println("Missao: " + dadosMissao.getNomeMissao());
        System.out.println("Tripulantes: " + dadosMissao.getNumeroTripulantes());
        System.out.println("Trajetoria: " + dadosMissao.getTrajetoria());
        System.out.printf("Combustivel: %.1f%%%n", dadosMissao.getNivelCombustivel());

        System.out.println("\nAcoes: 1-Ver coordenadas (senha)  2-Abastecer/ajustar combustivel"
                + "  3-Definir tripulantes  4-Definir trajetoria");
        int acao = lerInteiro("Acao (0 para voltar): ");
        switch (acao) {
            case 1 -> {
                String senha = lerTexto("Informe o codigo de acesso: ");
                System.out.println("Coordenadas: " + dadosMissao.getCoordenadas(senha));
            }
            case 2 -> {
                double nivel = lerDouble("Novo nivel de combustivel (0-100): ");
                dadosMissao.setNivelCombustivel(nivel);
            }
            case 3 -> {
                int trip = lerInteiro("Numero de tripulantes: ");
                dadosMissao.setNumeroTripulantes(trip);
            }
            case 4 -> {
                String traj = lerTexto("Nova trajetoria: ");
                dadosMissao.setTrajetoria(traj);
            }
            default -> { /* volta ao menu */ }
        }
    }

    //simula alertas

    private void simularAlertas() {
        System.out.println("----- SIMULACAO DE ALERTAS -----");
        System.out.println("Lendo todos os sensores e verificando limites...\n");

        boolean houveAlerta = false;
        for (Sensor s : sensores) {
            if (!s.verificarFuncionamento()) {
                continue;
            }
            double valor = s.lerValor();
            String nivel = classificarLeitura(valor, s.getLimiteAlerta());
            if (!nivel.equals("OK")) {
                houveAlerta = true;
                System.out.printf("%s -> %s = %.1f %s (limite %.1f)%n",
                        nivel, s.retornarTipo(), valor, s.getUnidade(), s.getLimiteAlerta());
            }
        }

        // Alerta automatico de combustivel da missao
        if (dadosMissao.combustivelBaixo()) {
            houveAlerta = true;
            System.out.printf("[CRITICO] Combustivel da missao em %.1f%% (abaixo de 20%%)!%n",
                    dadosMissao.getNivelCombustivel());
        }

        if (!houveAlerta) {
            System.out.println("Todos os sistemas dentro dos limites. Tudo normal!");
        }
    }

    //5) STATUS COMPLETO

    private void exibirStatusCompleto() {
        System.out.println("################ STATUS COMPLETO ################");

        System.out.println("\n[SENSORES]");
        for (Sensor s : sensores) {
            // executarDiagnostico() vem da classe abstrata ComponenteEspacial
            System.out.println("  - " + ((ComponenteEspacial) s).executarDiagnostico());
        }

        System.out.println("\n[PROPULSAO]");
        for (SistemaPropulsao p : propulsores) {
            System.out.printf("  - %s | %s | potencia: %.0f%% | empuxo: %.2f kN%n",
                    p.getTipo(),
                    p.isLigado() ? "LIGADO" : "DESLIGADO",
                    p.getPotenciaAtual(),
                    p.calcularEmpuxo());
        }

        System.out.println("\n[MISSAO]");
        System.out.println("  - Nome: " + dadosMissao.getNomeMissao());
        System.out.println("  - Tripulantes: " + dadosMissao.getNumeroTripulantes());
        System.out.println("  - Trajetoria: " + dadosMissao.getTrajetoria());
        System.out.printf("  - Combustivel: %.1f%%%s%n",
                dadosMissao.getNivelCombustivel(),
                dadosMissao.combustivelBaixo() ? "  <-- BAIXO!" : "");
        System.out.println("  - Coordenadas: [PROTEGIDAS POR SENHA]");
        System.out.println("#################################################");
    }

    // Alertas

    /**
     * Classifica uma leitura em relacao ao limite, devolvendo o nivel de alerta.
     * - OK       : valor com folga abaixo do limite.
     * - ATENCAO  : chegando perto do limite (>= 80% dele).
     * - ALERTA   : passou do limite.
     * - CRITICO  : muito acima do limite (>= 130% dele).
     */
    private String classificarLeitura(double valor, double limite) {
        double razao = valor / limite;
        if (razao >= 1.3) {
            return "[CRITICO]";
        } else if (razao >= 1.0) {
            return "[ALERTA]";
        } else if (razao >= 0.8) {
            return "[ATENCAO]";
        } else {
            return "OK";
        }
    }


//leitura
    private int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        while (true) {
            String linha = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                System.out.print("Digite um numero inteiro valido: ");
            }
        }
    }

    private double lerDouble(String mensagem) {
        System.out.print(mensagem);
        while (true) {
            String linha = scanner.nextLine().trim().replace(",", ".");
            try {
                return Double.parseDouble(linha);
            } catch (NumberFormatException e) {
                System.out.print("Digite um numero valido: ");
            }
        }
    }

    private String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }


//main
    public static void main(String[] args) {
        SistemaMonitoramento plataforma = new SistemaMonitoramento();
        plataforma.iniciar();
    }
}
