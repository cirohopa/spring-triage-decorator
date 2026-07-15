# 🚦 Motor de Triagem de Tickets (Design Patterns em Spring Boot)

## 📖 Sobre o Projeto
Este projeto foi desenvolvido como resolução do desafio de Padrões de Projeto (Design Patterns) da DIO. O objetivo central é demonstrar a aplicação prática de padrões estruturais e comportamentais (GoF) em uma API RESTful moderna com Spring Boot, evitando a construção de um sistema de operações CRUD anêmicas.

O domínio escolhido simula o núcleo de um sistema de suporte corporativo. O motor capta mensagens de entrada (via Webhook), submete o conteúdo a uma esteira de análise (simulando uma avaliação por inteligência artificial) e roteia a demanda para canais específicos, como o Telegram, baseado em regras de prioridade rígidas tipadas via Enums.

## 🏗️ Decisões Arquiteturais e Padrões Aplicados

Em uma abordagem ingênua, o processamento e a escalada de tickets frequentemente resultam em um `Controller` ou `Service` massivo, repleto de condicionais (`if/else`) fortemente acopladas. Para mitigar essa complexidade acidental e respeitar os princípios SOLID (especialmente o *Open/Closed Principle*), a arquitetura foi desenhada sobre dois padrões fundamentais, adaptados para o contêiner de Inversão de Controle (IoC) do Spring:

*   **Observer (Orientação a Eventos para Desacoplamento):**
    A camada Web (`WebhookController`) não conhece a regra de negócio. Ela apenas recebe o payload, constrói a entidade base e publica um `TicketRecebidoEvent` através do `ApplicationEventPublisher`. Isso garante que o motor processe a demanda de forma reativa, permitindo que a requisição original seja respondida imediatamente (Status 200 OK) sem aguardar o processamento síncrono.

*   **Decorator (Extensibilidade Dinâmica de Comportamentos):**
    O processamento do ticket não é monolítico. A interface `ProcessadorTicket` atua como contrato para uma linha de montagem flexível configurada via `@Bean`:
    1.  `ProcessadorBase`: Ponto final da cadeia, responsável por consolidar o estado (simulando persistência).
    2.  `TriagemIA_Decorator`: Envolve a base. Analisa o texto do ticket e altera dinamicamente seu estado/prioridade.
    3.  `NotificadorTelegram_Decorator`: Envolve a IA. Escuta o resultado do processamento interno e dispara alertas externos exclusivamente se o estado final for mapeado como crítico.

    *Resultado:* Novos comportamentos (como um `FiltroSpam_Decorator`) podem ser empilhados na configuração sem a necessidade de alterar as classes existentes.

## 🛠️ Tecnologias Utilizadas
*   **Java 17+**
*   **Spring Boot 3** (Web, Context/Event Listener, Validation)
*   **Lombok** (Redução de boilerplate para injeção via construtor nos Decorators)

## 🚀 Como Testar
O sistema não exige banco de dados para validar a arquitetura. Todo o fluxo pode ser auditado via logs do console.

1. Clone o repositório e execute a classe `TriagemApplication`.
2. Envie um `POST` para `http://localhost:8080/webhook/entrada` com o seguinte payload (JSON):

```json
{
  "texto": "O servidor principal caiu. É URGENTE!",
  "usuario": "carlos.admin"
}