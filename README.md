# A5.2 — Refatoração II

**Tópicos Avançados de POO · 2026/27**

Nesta aula, uma aplicação de **gestão de entregas** serve para estudar *code smells* que afetam a forma como os dados e os comportamentos estão distribuídos entre classes. O projeto inicial funciona. O objetivo é melhorar a organização do código **sem mudar os resultados observáveis**.

Os slides apresentam primeiro os *smells* e cada técnica com exemplos gerais. Este README descreve a aplicação e as três atividades práticas.

## Objetivos

1. Identificar e distinguir **Data Clump**, **Primitive Obsession**, **Data Class**, **Feature Envy**, **Inappropriate Intimacy** e **Message Chain** em código concreto.
2. Aplicar **Extract Class**, **Replace Array with Object**, **Move Method** e **Hide Delegate**, justificando cada transformação.
3. Preservar os textos devolvidos, as alterações ao estado das entregas e os comportamentos cobertos pelos testes.

## Estrutura do projeto Maven

```text
src/main/java/pt/unips/estsetubal/tapoo/refactoring/a52/
├── Main.java
├── exercise1/
│   └── ShippingService.java
├── exercise2/
│   ├── Delivery.java
│   └── DeliveryService.java
└── exercise3/
    ├── Address.java
    ├── Customer.java
    ├── Order.java
    ├── Shipment.java
    └── ShipmentPrinter.java

src/test/java/pt/unips/estsetubal/tapoo/refactoring/a52/
├── exercise1/ShippingServiceTest.java
├── exercise2/DeliveryServiceTest.java
└── exercise3/ShipmentPrinterTest.java
```

As três áreas pertencem à **mesma aplicação**, mas cada package pode ser refatorado de forma independente. A classe `Address` que já existe em `exercise3` serve o exemplo de navegação; no **exercício 1**, deve criar outra `Address` no seu próprio package. O projeto usa Java 21, Maven e JUnit 5.

## Antes de começar

Execute `Main` e os testes. 

Registe os textos apresentados e observe o comportamento dos métodos públicos. Depois, para **cada exercício**:

1. Indique a classe e o método onde encontra cada *smell*, apresentando uma evidência no código.
2. Explique por que razão a técnica escolhida melhora esse caso.
3. Aplique uma alteração pequena e execute novamente os testes.
4. Compare os resultados com os que observou antes da refatoração.

Se descobrir um comportamento importante sem cobertura, acrescente um **teste de caracterização antes de mudar o código**. Não introduza regras novas durante a refatoração.

## Exercício 1 — O destino da entrega

**Package:** `exercise1` · **Classe fornecida:** `ShippingService` · **Classe a criar:** `Address`.

O serviço recebe repetidamente `street`, `city` e `postalCode`. Dentro da classe, o destino é guardado num `String[]`: o significado de cada elemento depende de um índice numérico. A classe também constrói etiquetas de envio.

| Operação pública inicial | Comportamento a preservar |
| --- | --- |
| `ShippingService(String street, String city, String postalCode)` | Define o primeiro destino. |
| `changeDestination(String street, String city, String postalCode)` | Substitui o destino atual. |
| `destinationLabel()` | Devolve uma etiqueta com rua, cidade e código postal. |
| `shipmentSummary()` | Devolve um resumo textual do destino. |

Para o destino **Rua A**, **Setúbal**, **2900-100**, os textos são exatamente:

```text
Destination: Rua A | Setúbal | 2900-100
Shipment to Rua A, Setúbal (2900-100)
```

**Tarefas**

1. Identifique os indícios de **Data Clump** e **Primitive Obsession**. Explique por que um `String[]` obriga o leitor a conhecer as posições dos dados.
2. Crie `Address` no package `exercise1` com os elementos do destino identificados por nome. Aplique **Extract Class** para separar a responsabilidade pelos dados do endereço de `ShippingService` e **Replace Array with Object** para abandonar os índices numéricos.
3. Faça os métodos que trabalham internamente com o destino receber o novo objeto. Preserve as operações públicas iniciais como adaptadores, caso introduza novas assinaturas que aceitem `Address`; assim, os clientes e os testes existentes continuam a funcionar.
4. Ajuste o `Main` para demonstrar a nova representação. Confirme que as etiquetas são iguais antes e depois de mudar o destino.

**Verificação:** teste também a mudança para **Av. da República**, **Lisboa**, **1000-001**. `destinationLabel()` deve devolver `Destination: Av. da República | Lisboa | 1000-001`. A nova classe pode vir a ser um lugar para validar endereços, mas **não acrescente validações nesta atividade**: isso alteraria o comportamento inicial.

## Exercício 2 — Quem deve gerir o estado da entrega?

**Package:** `exercise2` · **Classes fornecidas:** `Delivery` e `DeliveryService`.

`Delivery` contém uma referência, o número de dias previstos e uma indicação de envio expresso. Inicialmente oferece sobretudo getters e setters. `DeliveryService` lê estes valores, altera os dias previstos e constrói uma descrição.

| Operação pública inicial | Comportamento a preservar |
| --- | --- |
| `postpone(Delivery delivery, int days)` | Acrescenta `days` aos dias previstos da entrega. |
| `describe(Delivery delivery)` | Devolve referência, dias previstos e tipo de envio. |

Por exemplo, para uma entrega `D-17` normal prevista para **2 dias**:

```text
D-17 | 2 days | standard
```

Após `postpone(delivery, 2)`, a descrição passa a `D-17 | 4 days | standard`. Para um envio expresso, a última palavra é `express`.

**Tarefas**

1. Explique o que permite reconhecer **Data Class** em `Delivery`, **Feature Envy** em métodos do serviço e **Inappropriate Intimacy** na manipulação do estado através de getters e setters.
2. Aplique **Move Method** às operações que pertencem à entrega. Faça a classe `Delivery` gerir o seu próprio estado e produzir a informação que depende dos seus dados.
3. Preserve a interface pública de `DeliveryService` através de delegação para as novas operações, para que os clientes existentes continuem a funcionar.
4. Execute os testes de adiamento e descrição após cada deslocação de comportamento.

**Nota:** a intenção é deslocar as regras para junto dos dados, sem mudar os textos, a ordem de apresentação ou a forma como os dias são acrescentados. Avalie se os setters ainda devem ser usados pelos clientes, mas não remova assinaturas públicas usadas pelos testes nesta atividade.

## Exercício 3 — Uma cadeia de chamadas no cliente

**Package:** `exercise3` · **Classes fornecidas:** `Address`, `Customer`, `Order`, `Shipment` e `ShipmentPrinter`.

Para construir a etiqueta de destino, `ShipmentPrinter` navega desde `Shipment` até à cidade guardada em `Address`:

```java
shipment.getOrder().getCustomer().getAddress().getCity()
```

O texto devolvido por `ShipmentPrinter.destinationLabel(Shipment)` começa por `Destination: `, seguido da cidade. Por exemplo:

```text
Destination: Setúbal
```

**Tarefas**

1. Identifique o *smell* **Message Chain** e as relações internas que `ShipmentPrinter` precisa de conhecer.
2. Aplique **Hide Delegate**: disponibilize em `Shipment` uma operação que forneça a cidade ao cliente e atualize `ShipmentPrinter` para a utilizar. Mantenha o texto final e a assinatura pública de `destinationLabel(Shipment)`.
3. Execute os testes com duas cidades distintas. Verifique que o cliente já não navega explicitamente pelo grafo de objetos.

**Pergunta de reflexão:** criar um método de delegação para cada detalhe de cada objeto seria sempre uma boa ideia? Justifique onde colocaria o limite.

## Critérios de conclusão

- `Main` continua a executar e os testes de caracterização continuam a passar.
- Os mesmos destinos produzem **os mesmos textos** em `exercise1` e `exercise3`.
- O estado e a descrição da entrega em `exercise2` mantêm o comportamento observado inicialmente.
- Cada classe criada ou alterada tem uma responsabilidade que consegue explicar; os métodos públicos existentes continuam disponíveis.
- Consegue associar a cada alteração o *smell* encontrado e a técnica utilizada.

## Referências

- Macedo, Patrícia (2026). *Tópicos Avançados de Programação Orientada a Objeto: Refactoring*. Sebenta, secções 1, 2.1, 2.3 e 3.1–3.5.
- [Refactoring.Guru — Code Smells](https://refactoring.guru/refactoring/smells) e [Refactoring Techniques](https://refactoring.guru/refactoring/techniques).
- [Extract Class](https://refactoring.guru/extract-class), [Replace Array with Object](https://refactoring.guru/replace-array-with-object), [Move Method](https://refactoring.guru/move-method) e [Hide Delegate](https://refactoring.guru/hide-delegate).
