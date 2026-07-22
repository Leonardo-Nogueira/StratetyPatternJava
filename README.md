# Exemplo Prático de Strategy Pattern no Spring Boot

Este projeto demonstra a implementação prática do padrão de projeto **Strategy** em uma aplicação Spring Boot, comparando duas abordagens distintas para a resolução dinâmica de comportamento: a tradicional (utilizando instruções condicionais `switch-case`) e a avançada (utilizando a injeção de dependência e registro dinâmico do Spring).

---

## 🛠️ Estrutura do Projeto

Os principais componentes do padrão estão localizados em:
*   **Controller:** [StrategyPatternController.java](file:///c:/Users/User/Documents/projects/strategy/src/main/java/com/pattern/strategy/controller/strategy/StrategyPatternController.java) - Expõe os endpoints HTTP para testar as duas abordagens.
*   **Interface da Estratégia:** [PaymentGatewayStrategyInterface.java](file:///c:/Users/User/Documents/projects/strategy/src/main/java/com/pattern/strategy/service/strategy/PaymentGatewayStrategyInterface.java) - Define o contrato comum para as estratégias de pagamento.
*   **Serviço Tradicional:** [StrategyPatternService.java](file:///c:/Users/User/Documents/projects/strategy/src/main/java/com/pattern/strategy/service/strategy/StrategyPatternService.java) - Implementa a resolução clássica via `switch-case`.
*   **Serviço Otimizado (Bonus):** [StrategyPatternBonusService.java](file:///c:/Users/User/Documents/projects/strategy/src/main/java/com/pattern/strategy/service/strategy/StrategyPatternBonusService.java) - Implementa o padrão de forma dinâmica e automatizada através do Spring.
*   **Estratégias de Pagamento:**
    *   [CreditCardPayment.java](file:///c:/Users/User/Documents/projects/strategy/src/main/java/com/pattern/strategy/service/strategy/CreditCardPayment.java) (Tipo: 1)
    *   [CashPayment.java](file:///c:/Users/User/Documents/projects/strategy/src/main/java/com/pattern/strategy/service/strategy/CashPayment.java) (Tipo: 2)
    *   [PixPayment.java](file:///c:/Users/User/Documents/projects/strategy/src/main/java/com/pattern/strategy/service/strategy/PixPayment.java) (Tipo: 3)

---

## 🔄 Comparação de Abordagens

### 1. Abordagem Tradicional (`switch-case`)
Implementada em [StrategyPatternService.java](file:///c:/Users/User/Documents/projects/strategy/src/main/java/com/pattern/strategy/service/strategy/StrategyPatternService.java):
```java
var paymentStrategyType = switch (paymentType) {
    case 1 -> new CreditCardPayment();
    case 2 -> new CashPayment();
    case 3 -> new PixPayment();
    default -> throw new IllegalArgumentException("Invalid payment type");
};
```
*   **Problemas:**
    *   **Violação do Open-Closed Principle (OCP):** Toda vez que uma nova forma de pagamento for adicionada, esta classe precisará ser modificada para incluir um novo `case`.
    *   **Instanciação manual (`new`):** As estratégias são instanciadas diretamente com o operador `new`. Isso faz com que elas não sejam gerenciadas pelo container de inversão de controle (IoC) do Spring, impedindo-as de utilizar injeção de dependência (`@Autowired`, injeção por construtor, etc.).

---

### 2. Abordagem Otimizada com Injeção Dinâmica
Implementada em [StrategyPatternBonusService.java](file:///c:/Users/User/Documents/projects/strategy/src/main/java/com/pattern/strategy/service/strategy/StrategyPatternBonusService.java):
```java
private final Map<Integer, PaymentGatewayStrategyInterface> paymentGateways;

public StrategyPatternBonusService(List<PaymentGatewayStrategyInterface> paymentGateways) {
    this.paymentGateways = paymentGateways.stream()
            .collect(Collectors.toMap(PaymentGatewayStrategyInterface::paymentType, Function.identity()));
}
```
*   **Como funciona:**
    1.  Cada classe de pagamento é um componente gerenciado pelo Spring (`@Service`) e define seu próprio identificador através do método `paymentType()`.
    2.  O Spring injeta automaticamente todas as instâncias que implementam [PaymentGatewayStrategyInterface](file:///c:/Users/User/Documents/projects/strategy/src/main/java/com/pattern/strategy/service/strategy/PaymentGatewayStrategyInterface.java) em uma `List` no construtor de [StrategyPatternBonusService](file:///c:/Users/User/Documents/projects/strategy/src/main/java/com/pattern/strategy/service/strategy/StrategyPatternBonusService.java).
    3.  A lista é convertida em um `Map` chave-valor durante a inicialização, garantindo busca rápida $O(1)$ sem a necessidade de blocos condicionais.
*   **Vantagens:**
    *   **100% aderente ao Open-Closed Principle:** Para adicionar um novo pagamento, basta criar uma nova classe que implemente a interface e anotá-la com `@Service`. O serviço principal registrará a nova estratégia automaticamente sem precisar de alterações.
    *   **Gerenciamento total do Spring:** Como os objetos são instanciados pelo Spring, eles podem injetar outras dependências (como bancos de dados, clients HTTP ou componentes de configuração).

---

## 🚀 Como Executar e Testar

Os endpoints configurados no [StrategyPatternController.java](file:///c:/Users/User/Documents/projects/strategy/src/main/java/com/pattern/strategy/controller/strategy/StrategyPatternController.java) são:

### 1. Testar a abordagem tradicional:
Execute uma requisição GET substituindo `{paymentType}` pelo ID desejado (1 para Cartão, 2 para Dinheiro, 3 para Pix):
```http
GET http://localhost:8080/strategy/pay/{paymentType}
```

### 2. Testar a abordagem otimizada (Bonus):
Execute uma requisição GET substituindo `{paymentType}` pelo ID correspondente:
```http
GET http://localhost:8080/strategy/pay-with-bonus/{paymentType}
```
