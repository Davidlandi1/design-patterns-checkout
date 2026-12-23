# Design Patterns na Prática: Sistema de Checkout (Java)

Projeto desenvolvido para o desafio **Design Patterns com Java: Dos Clássicos (GoF) ao Spring Framework** da DIO, aplicando padrões de projeto em Java puro para simular a validação e o fechamento de pedidos.

## Padrões Aplicados

* **Singleton (`ConfiguracaoSistema`)**: garante uma instância única para fornecer parâmetros globais do sistema (como a taxa de serviço).
* **Strategy (`EstrategiaDesconto`)**: permite trocar a regra de desconto em tempo de execução (`SemDesconto`, `DescontoCupom`, `DescontoVip`) sem depender de condicionais extensas.
* **Chain of Responsibility (`ValidadorPedido`)**: encadeia validações independentes (`ValidadorValorMinimo` e `ValidadorLimite`) antes de aprovar o pedido.
* **Facade (`CheckoutFacade`)**: centraliza e simplifica o fluxo de validação, cálculo de desconto e aplicação de taxa em uma única chamada.

## Como Executar

1. Clone o repositório e abra a pasta no IntelliJ IDEA (ou outra IDE Java).
2. Certifique-se de estar usando **Java 17+**.
3. Execute a classe `com.checkout.Main`.
