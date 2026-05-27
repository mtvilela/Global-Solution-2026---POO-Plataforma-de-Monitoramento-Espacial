# Global Solution 2026 - POO: Plataforma de Monitoramento Espacial

Plataforma de monitoramento de sistemas espaciais feita em **Java**, demonstrando os
4 pilares de POO pedidos: **Classe Abstrata, Interface, Encapsulamento e Herança**,
além de um **Sistema de Alertas** com menu interativo.

## Como compilar e executar

Dentro da pasta `projeto-espacial/`:

```bash
javac *.java
java SistemaMonitoramento
```

> Requer Java instalado (`java -version`). Testado com OpenJDK.

## Estrutura do projeto

| Arquivo | Conceito | Papel |
|---|---|---|
| `ComponenteEspacial.java` | **Classe Abstrata** | Molde dos componentes (id, nome, status, temperatura); métodos `ligar`/`desligar`; método abstrato `executarDiagnostico()` |
| `Sensor.java` | **Interface** | Contrato: `lerValor`, `verificarFuncionamento`, `retornarTipo`, limites e detecção |
| `SensorTemperatura.java` | Interface + Herança | `extends ComponenteEspacial` e `implements Sensor` |
| `SensorPressao.java` | Interface + Herança | idem |
| `SensorRadiacao.java` | Interface + Herança | idem |
| `DadosMissao.java` | **Encapsulamento** | Atributos privados, getters/setters com validação, coordenadas protegidas por senha |
| `SistemaPropulsao.java` | **Herança** (abstrata) | Base comum dos motores; valida potência (0–100); métodos abstratos `acelerar`, `calcularEmpuxo` |
| `PropulsaoQuimica.java` | Herança | `extends SistemaPropulsao`, usa `super()`, sobrescreve `acelerar()` |
| `PropulsaoEletrica.java` | Herança | `extends SistemaPropulsao`, usa `super()`, comportamento diferente |
| `SistemaMonitoramento.java` | Classe principal | Menu interativo, loop principal, leitura de entrada e Sistema de Alertas |

## Mapa dos critérios de avaliação

### Classe Abstrata (2,0)
- `ComponenteEspacial` é `abstract` e não pode ser instanciada.
- Método abstrato `executarDiagnostico()` — toda subclasse implementa.
- Classes concretas que herdam dela: `SensorTemperatura`, `SensorPressao`, `SensorRadiacao` (via `extends`).

### Interface (2,0)
- Interface `Sensor` com métodos obrigatórios.
- Implementada por 3 classes diferentes (via `implements`).

### Encapsulamento (2,0)
- `DadosMissao` com todos os atributos `private`.
- Getters/setters com validação (combustível 0–100, tripulantes ≥ 0).
- Coordenadas e código de acesso protegidos por **senha**.
- Alerta automático quando combustível < 20%.

### Herança (2,0)
- `SistemaPropulsao` abstrata + 2 tipos (`PropulsaoQuimica`, `PropulsaoEletrica`).
- Uso de `super()` (construtor e `super.definirPotencia(...)`).
- `acelerar()` sobrescrito com comportamento diferente em cada tipo.
- Atributos específicos por tipo (combustível/consumo vs. painéis/eficiência).

### Sistema de Alertas (2,0)
- Verifica sensores automaticamente e detecta valores acima do limite.
- Níveis diferenciados: **ATENÇÃO**, **ALERTA**, **CRÍTICO**.
- Menu interativo para interação com o usuário.

## Menu do sistema

```
 1 - Verificar sensores
 2 - Controlar propulsao
 3 - Gerenciar dados da missao
 4 - Simular alertas
 5 - Exibir status completo
 0 - Sair
```

> Dica para o print de entrega: rode o programa, use a opção **5 (Status completo)**
> e a opção **4 (Simular alertas)** — elas mostram quase todos os conceitos numa só tela.

> Observação: a senha padrão da missão de exemplo é `1234` (definida em `SistemaMonitoramento`).
