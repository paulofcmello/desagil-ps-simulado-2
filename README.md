desagil-ps-simulado-2
======================

Prova Substitutiva (**Simulado 2**) da disciplina *Desenvolvimento Colaborativo Ágil* do Insper.

Simulado de treino, no mesmo formato das provas [intermediária](https://ensino.hashi.pro.br/desagil/prova/intermediaria/) e [final](https://ensino.hashi.pro.br/desagil/prova/final/). Não é material oficial da disciplina.


## Avisos

Na Questão 1, use o template de diagrama e o diagrams.net. Setas que não estão no template derrubam o conceito.

Nas Questões 2 e 3, código com erro de compilação (vermelho) recebe I ou D. Entre um arquivo incompleto e um arquivo com erro, entregue o incompleto.

Nas Questões 2 e 3, código com aviso de compilação (amarelo) dificilmente recebe conceito máximo.

Nas Questões 2, 3 e 4, usar recurso de Java que não foi dado em aula leva a I ou D.

Na Questão 4, leia o nível C da rubrica. A descrição do pull request é obrigatória, mesmo com o código perfeito.

Confira na página do seu repositório se tudo foi enviado. Sem push, a prova vale zero.


## Instruções

Primeiramente, clique no botão **Use this template** e selecione **Create a new repository** para criar uma cópia deste repositório.

Em seguida, dê um nome a essa cópia, selecione **Private** e clique em **Create repository**.

Clone a cópia (não clone o original).

Para as Questões 1, 2 e 3, fique na branch `main`, modifique o código no IDEA e registre no repositório. Faça quantos commits e pushs quiser, mas só vale o que estiver na `main` dentro do prazo.

Para a Questão 4, crie outra branch, modifique o código no IDEA e faça um pull request **para a sua cópia**. Só vale o último pull request aberto antes do final da prova.


## Regras

A duração da prova é de **240 minutos**. Cronometre.

Consulta só a uma folha A4 frente e verso, manuscrita por você.

Sem internet além deste enunciado, sem outras pessoas e sem inteligência artificial (desligue qualquer plugin de IA no IDEA).

Rascunho em papel ou na mesma máquina é permitido.


## Rubricas

As rubricas são as mesmas das provas reais. O texto oficial está na [página da prova intermediária](https://ensino.hashi.pro.br/desagil/prova/intermediaria/#rubricas). Resumo:

Os critérios são cumulativos: para atingir C você precisa atingir D, e assim por diante.

| | Questão 1 | Questões 2 e 3 | Questão 4 |
|---|---|---|---|
| **D** | Diagrama não-trivial e coerente com o enunciado. | Código não-trivial e coerente com o enunciado. | Proposta não-trivial (nada de só renomear ou mexer em espaços). |
| **C** | Maioria das classes, atributos, métodos e relações, todos os tipos de relação e critérios claros para incluir e direcionar. | Sem erro de compilação. Maioria das classes, atributos e métodos, incluindo os não-triviais, todas as heranças (Q2). Maioria das inicializações e asserções, todos os tipos de asserção (Q3). | Refatoração válida justificada por abstração (quais detalhes foram escondidos, qual conceito os substituiu) ou coesão (quais responsabilidades foram separadas). |
| **B** | Tudo desenhado, com no máximo problemas pontuais. | Tudo escrito, com no máximo problemas pontuais. Na Q3, sem mocks inadequados. | Descrição clara o bastante para entender sem ler os commits, e as ideias principais implementadas. |
| **A** | Sem problemas de arquitetura ou modelagem, no padrão de Java da disciplina, legível e consistente. | Sem avisos, sem problemas, no padrão da disciplina, sem código ineficiente ou complexo à toa. Na Q3, mocks sempre que adequado. | Implementado, no padrão de Java e de Git da disciplina. |


## Enunciados

### Questão 1

Desenhe o diagrama de classes do projeto igym. Esse diagrama deve representar, quando houver:

* classes;

* atributos;

* métodos;

* associações;

* agregações;

* extensões,

a partir das especificações dadas em aula.

Métodos privados, getters, setters e construtores devem ser omitidos. Métodos devem ser escritos apenas na superclasse mais alta que os define. Não podem ser escritos em uma subclasse, mesmo que ela os sobrescreva.

Para desenhar, use o mesmo template das provas e o programa diagrams.net.

Copie apenas um arquivo de imagem (de preferência PNG) para a raiz (pasta mais alta) do projeto igym. Não entregue PDF.

### Questão 2

Considere o projeto idelivery. É um sistema open-source concorrente dos aplicativos de entrega de comida.

Você foi contratado para implementar uma parte da arquitetura básica dessa plataforma. Mais especificamente, a parte que representa os conceitos ilustrados e descritos abaixo.

```mermaid
classDiagram
    class Item {
        -String nome
        -double preco
        -int quantidade
        +subtotal() double
    }
    class Cupom {
        <<abstract>>
        -String codigo
        -double minimo
        +valido(double total) boolean
        +desconto(double total)* double
        +aplica(double total) double
    }
    class CupomPercentual {
        -int percentual
    }
    class CupomFixo {
        -double valor
    }
    class Pedido {
        -int id
        -String bairro
        -List~Item~ itens
        -Cupom cupom
        -Entregador entregador
        -boolean entregue
        +totalItens() int
        +getItem(int indice) Item
        +adiciona(Item item) void
        +subtotal() double
        +total() double
        +maisCaro() Item
        +entrega() void
    }
    class Entregador {
        -String nome
        -int capacidade
        -List~Pedido~ pedidos
        -Map~String,Integer~ entregas
        +totalPedidos() int
        +getPedido(int indice) Pedido
        +emAberto() int
        +aceita(Pedido pedido) void
        +entrega(int indice) void
        +entregasEm(String bairro) int
    }
    class Restaurante {
        -String nome
        -List~Entregador~ entregadores
        +despacha(Pedido pedido) Entregador
        +faturamento() double
    }
    Cupom <|-- CupomPercentual
    Cupom <|-- CupomFixo
    Pedido o--> Item
    Pedido --> Cupom
    Pedido --> Entregador
    Entregador o--> Pedido
    Restaurante o--> Entregador
```

Use os nomes de classes, métodos e atributos que estão no diagrama acima. Evite, em particular, acentos e cedilhas.

#### Item (`Item.java`)

Possui um nome (string) que pode ser lido por código de outras classes, não pode ser escrito por código de outras classes e deve ser recebido na construção.

Possui um preço unitário (real) que pode ser lido por código de outras classes, não pode ser escrito por código de outras classes e deve ser recebido na construção… com uma ressalva: se o preço recebido for negativo, ele deve ser corrigido para 0.

Possui uma quantidade (inteiro) que pode ser lida por código de outras classes, não pode ser escrita por código de outras classes e deve ser recebida na construção… com uma ressalva: ela deve estar entre 1 e 10. Ou seja:

- se a quantidade recebida for menor que 1, ela deve ser corrigida para 1;
- se a quantidade recebida for maior que 10, ela deve ser corrigida para 10.

Possui um método que não recebe nada e devolve o preço multiplicado pela quantidade.

#### Cupom (`Cupom.java`)

Possui um código (string) que pode ser lido por código de outras classes, não pode ser escrito por código de outras classes e deve ser recebido na construção.

Possui um valor mínimo de pedido (real) que pode ser lido por código de outras classes, não pode ser escrito por código de outras classes e deve ser recebido na construção… com a mesma ressalva do preço do item: se for negativo, deve ser corrigido para 0.

Possui um método que recebe um total e devolve um booleano que indica se o cupom é válido para esse total, ou seja, se o total é maior ou igual ao mínimo.

Possui um método que recebe um total e devolve o valor do desconto (real) para esse total. A implementação desse método deve ser definida em subclasses.

Possui um método que recebe um total e devolve um real. Esse método deve:

- se o cupom não é válido para esse total, lançar uma `IllegalArgumentException` com a mensagem `"cupom inválido"`;
- se é válido, devolver o total menos o desconto para esse total.

#### Cupom percentual (`CupomPercentual.java`)

É um caso particular de cupom.

Possui um percentual (inteiro) que pode ser lido por código de outras classes, não pode ser escrito por código de outras classes e deve ser recebido na construção, junto com o código e o mínimo… com uma ressalva: ele deve estar entre 5 e 50, com a mesma lógica de correção da quantidade do item.

Sobrescreve o método que recebe um total e devolve o desconto. Para um cupom percentual, o desconto é o percentual do total. Por exemplo, 10% de 100.0 é 10.0.

#### Cupom fixo (`CupomFixo.java`)

É um caso particular de cupom.

Possui um valor (real) que pode ser lido por código de outras classes, não pode ser escrito por código de outras classes e deve ser recebido na construção, junto com o código e o mínimo.

Sobrescreve o método que recebe um total e devolve o desconto. Para um cupom fixo, o desconto é o próprio valor, independentemente do total.

Sobrescreve o método que recebe um total e devolve se o cupom é válido. Esse método deve:

- seguir o comportamento original (`super`) e, se o cupom não é válido por esse critério, devolver `false`;
- caso contrário, devolver se o total é pelo menos o dobro do valor do cupom.

#### Pedido (`Pedido.java`)

Possui um identificador inteiro que pode ser lido por código de outras classes, não pode ser escrito por código de outras classes e deve ser recebido na construção.

Possui um bairro de entrega (string) que pode ser lido por código de outras classes, não pode ser escrito por código de outras classes e deve ser recebido na construção.

Possui uma lista de itens que não pode ser lida nem escrita por código de outras classes e deve ser inicializada como vazia.

Possui um cupom (objeto do tipo `Cupom`) que pode ser lido e escrito por código de outras classes e deve ser inicializado como `null`. Essa inicialização indica que o pedido começa sem cupom.

Possui um entregador (objeto do tipo `Entregador`) que pode ser lido e escrito por código de outras classes e deve ser inicializado como `null`. Essa inicialização indica que o pedido começa sem entregador.

Possui um booleano que indica se o pedido foi entregue. Esse booleano pode ser lido por código de outras classes, não pode ser escrito por código de outras classes e deve ser inicializado como `false`.

Possui um método que não recebe nada e devolve o total de itens da lista.

Possui um método que recebe um índice e devolve o item correspondente a esse índice na lista.

Possui um método que recebe um item e não devolve nada. Esse método deve:

- se o pedido já foi entregue, lançar uma `IllegalStateException` com a mensagem `"pedido já entregue"`;
- se a lista já tem um item com o mesmo nome, lançar uma `IllegalArgumentException` com a mensagem `"item repetido"`;
- caso contrário, adicionar o item à lista.

Possui um método `subtotal` que não recebe nada e devolve a soma dos subtotais de todos os itens da lista.

Possui um método `total` que não recebe nada e devolve um real. Esse método deve:

- calcular o subtotal do pedido;
- se o pedido tem cupom **e** esse cupom é válido para o subtotal, devolver o resultado de aplicar o cupom ao subtotal;
- caso contrário, devolver o próprio subtotal.

Note que, se o pedido tiver um cupom inválido, o total **não** deve lançar exceção.

Possui um método que não recebe nada e devolve o item mais caro, ou seja, o item com o **maior subtotal**. Em caso de empate, devolve o que aparece primeiro na lista. Se a lista estiver vazia, devolve `null`.

Possui um método `entrega` que não recebe nada e não devolve nada. Esse método deve:

- se o pedido não tem entregador, lançar uma `IllegalStateException` com a mensagem `"pedido sem entregador"`;
- se o pedido já foi entregue, lançar uma `IllegalStateException` com a mensagem `"pedido já entregue"`;
- caso contrário, definir como entregue.

#### Entregador (`Entregador.java`)

Possui um nome (deduza o tipo) que pode ser lido por código de outras classes, não pode ser escrito por código de outras classes e deve ser recebido na construção.

Possui uma capacidade (inteiro), que é o máximo de pedidos em aberto que ele pode carregar ao mesmo tempo. Ela pode ser lida por código de outras classes, não pode ser escrita por código de outras classes e deve ser recebida na construção… com uma ressalva: ela deve estar entre 1 e 3, com a mesma lógica de correção da quantidade do item.

Possui uma lista de pedidos que não pode ser lida nem escrita por código de outras classes e deve ser inicializada como vazia.

Possui um dicionário cujas chaves são bairros e cujos valores são quantidades de entregas feitas naquele bairro. Esse dicionário não pode ser lido nem escrito por código de outras classes e deve ser inicializado como vazio.

Possui um método que não recebe nada e devolve o total de pedidos da lista.

Possui um método que recebe um índice e devolve o pedido correspondente a esse índice na lista.

Possui um método que não recebe nada e devolve quantos pedidos da lista estão em aberto, ou seja, ainda **não** foram entregues.

Possui um método que recebe um pedido e não devolve nada. Esse método deve:

- se o pedido já tem entregador, lançar uma `IllegalArgumentException` com a mensagem `"pedido já tem entregador"`;
- se a quantidade de pedidos em aberto já é maior ou igual à capacidade, lançar uma `IllegalStateException` com a mensagem `"entregador lotado"`;
- caso contrário:
  - adicionar o pedido à lista;
  - definir o próprio entregador (`this`) como o entregador dele.

Note que, se alguma exceção for lançada, nem a lista nem o pedido podem ter sido modificados.

Possui um método que recebe um índice e não devolve nada. Esse método deve:

- obter o pedido correspondente a esse índice na lista;
- entregar esse pedido;
- obter o bairro dele;
- registrar mais uma entrega nesse bairro no dicionário. Se o bairro ainda não está no dicionário, ele deve passar a ter 1 entrega.

Possui um método que recebe um bairro e devolve quantas entregas foram feitas nesse bairro. Se o bairro não está no dicionário, devolve 0.

#### Restaurante (`Restaurante.java`)

Possui um nome (deduza o tipo) que pode ser lido por código de outras classes, não pode ser escrito por código de outras classes e deve ser recebido na construção.

Possui uma lista de entregadores que não pode ser lida nem escrita por código de outras classes e deve ser recebida na construção.

Possui um método que recebe um pedido e devolve um entregador. Esse método deve:

- entre os entregadores que **não estão lotados** (ou seja, cujos pedidos em aberto são menos que a capacidade), escolher o que tem **menos** pedidos em aberto. Em caso de empate, escolher o que aparece primeiro na lista;
- se nenhum entregador estiver disponível, lançar uma `IllegalStateException` com a mensagem `"nenhum entregador disponível"`;
- caso contrário, fazer o escolhido aceitar o pedido e devolver o escolhido.

Se quiser, pode usar a constante `Integer.MAX_VALUE`.

Possui um método que não recebe nada e devolve o faturamento do restaurante, ou seja, a soma dos totais de todos os pedidos **entregues** de todos os entregadores.


### Questão 3

Para verificar o funcionamento das classes acima, espera-se os casos de teste abaixo.

#### Testes de item (`ItemTest.java`)

- **constroi:** Cria um item com preço 40.0 e quantidade 2 e confirma que o nome, o preço e a quantidade são os que foram passados e que o subtotal é 80.0.
- **abaixo:** Cria um item com preço -5.0 e quantidade 0 e confirma que o preço é 0.0, a quantidade é 1 e o subtotal é 0.0.
- **acima:** Cria um item com preço 6.0 e quantidade 15 e confirma que a quantidade é 10 e o subtotal é 60.0.

#### Testes de cupom percentual (`CupomPercentualTest.java`)

- **constroi:** Cria um cupom com mínimo -10.0 e percentual 2 e outro com mínimo 30.0 e percentual 80. Confirma que:
  - o código do primeiro é o que foi passado;
  - o mínimo do primeiro é 0.0 e o do segundo é 30.0;
  - o percentual do primeiro é 5 e o do segundo é 50.
- **aplica:** Cria um cupom com mínimo 50.0 e percentual 10 e confirma que:
  - ele é válido para o total 50.0;
  - o desconto para 100.0 é 10.0;
  - aplicado a 100.0, ele devolve 90.0.
- **naoAplica:** Cria um cupom com mínimo 50.0 e percentual 10, confirma que ele não é válido para o total 49.0 e que aplicá-lo a 49.0 lança uma `IllegalArgumentException` com a mensagem `"cupom inválido"`.

#### Testes de cupom fixo (`CupomFixoTest.java`)

- **valido:** Cria um cupom com mínimo 30.0 e valor 20.0 e confirma que:
  - ele não é válido para 25.0 (abaixo do mínimo);
  - ele não é válido para 35.0 (acima do mínimo, mas menos que o dobro do valor);
  - ele é válido para 40.0.
- **aplica:** Cria um cupom com mínimo 30.0 e valor 20.0 e confirma que:
  - aplicado a 50.0, ele devolve 30.0;
  - aplicá-lo a 35.0 lança uma `IllegalArgumentException` com a mensagem `"cupom inválido"`.

#### Testes de pedido (`PedidoTest.java`)

- **constroi:** Cria um pedido e confirma que:
  - o identificador e o bairro são os que foram passados;
  - o total de itens é zero;
  - ele não tem cupom nem entregador;
  - ele não foi entregue;
  - o item mais caro é `null`.
- **repetido:** Cria um pedido, adiciona um item e tenta adicionar outro item com o mesmo nome. Confirma que uma `IllegalArgumentException` com a mensagem `"item repetido"` é lançada e que a lista tem o conteúdo e o tamanho esperados.
- **semCupom:** Cria um pedido sem cupom com dois itens de subtotais 40.0 e 10.0 e confirma que o subtotal e o total são 50.0.
- **comCupom:** Cria um pedido com dois itens de subtotais 40.0 e 10.0 e um cupom válido para 50.0 que, aplicado a 50.0, devolve 45.0. Confirma que o total é 45.0 e que o cupom foi aplicado.
- **cupomInvalido:** Cria um pedido com um item de subtotal 40.0 e um cupom **inválido** para 40.0. Confirma que o total é 40.0 e que o cupom **não** foi aplicado.
- **maisCaro:** Cria um pedido com três itens de subtotais 10.0, 40.0 e 40.0, nessa ordem. Confirma que o mais caro é o segundo.
- **entrega:** Cria um pedido, define um entregador e entrega. Confirma que:
  - ele foi entregue;
  - tentar adicionar um item lança uma `IllegalStateException` com a mensagem `"pedido já entregue"`;
  - o total de itens continua zero.
- **naoEntrega:** Cria um pedido, tenta entregar e confirma que uma `IllegalStateException` com a mensagem `"pedido sem entregador"` é lançada e que ele não foi entregue.

#### Testes de entregador (`EntregadorTest.java`)

- **constroi:** Cria um entregador com capacidade 0 e outro com capacidade 5. Confirma que:
  - o nome do primeiro é o que foi passado;
  - as capacidades são 1 e 3;
  - o primeiro tem zero pedidos, zero pedidos em aberto e zero entregas em qualquer bairro.
- **aceita:** Cria um entregador com capacidade 2 e faz ele aceitar dois pedidos. Confirma que:
  - ele foi definido como entregador em ambos;
  - a lista de pedidos tem o conteúdo e o tamanho esperados;
  - ele tem dois pedidos em aberto.
- **naoAceita:** Cria um entregador, tenta fazer ele aceitar um pedido que já tem entregador e confirma que uma `IllegalArgumentException` com a mensagem `"pedido já tem entregador"` é lançada e que a lista continua vazia.
- **lotado:** Cria um entregador com capacidade 1, faz ele aceitar um pedido e tenta fazer ele aceitar outro. Confirma que:
  - uma `IllegalStateException` com a mensagem `"entregador lotado"` é lançada;
  - ele **não** foi definido como entregador do segundo pedido;
  - a lista continua com um pedido só.
- **entrega:** Cria um entregador com capacidade 3, faz ele aceitar três pedidos, dos bairros Pinheiros, Moema e Pinheiros, e entrega os três a partir de seus índices. Confirma que:
  - os três pedidos foram entregues;
  - ele fez 2 entregas em Pinheiros, 1 em Moema e 0 na Lapa.

#### Testes de restaurante (`RestauranteTest.java`)

- **despacha:** Cria um restaurante com quatro entregadores, nessa ordem:
  - capacidade 3 e 3 em aberto;
  - capacidade 3 e 2 em aberto;
  - capacidade 2 e 1 em aberto;
  - capacidade 3 e 1 em aberto.

  Despacha um pedido e confirma que o entregador devolvido é o terceiro, que o terceiro aceitou o pedido e que nenhum outro aceitou.
- **naoDespacha:** Cria um restaurante com dois entregadores lotados e confirma que despachar um pedido lança uma `IllegalStateException` com a mensagem `"nenhum entregador disponível"`.
- **faturamento:** Cria um restaurante com dois entregadores. O primeiro tem dois pedidos: um entregue de total 50.0 e um não entregue de total 30.0. O segundo tem um pedido entregue de total 20.0. Confirma que o faturamento é 70.0.


### Questão 4

Abra o projeto ipark e faça um pull request para seu repositório (a cópia, não o original) que identifica e aproveita uma oportunidade de abstração ou uma oportunidade de melhorar coesão nesse projeto. Pode ser só abstração ou só coesão. Não é obrigatório identificar ambas.

Apresente essa oportunidade como descrição do pull request (não do commit). O texto deve destacar o conceito (abstração ou coesão) e especificar como esse conceito se aplica à proposta. A descrição deve ser suficiente para permitir entendimento da refatoração sem necessidade de ler commits.

Ao corrigir, considere apenas o último pull request aberto. Feche os outros.

#### Aviso

Você deve supor que algum código está usando a versão atual e não pode ser quebrado. Isso significa que nenhum método ou construtor pode ser apagado ou mudar de assinatura. Por outro lado, você pode usar sobrecarga para criar uma nova versão de um método ou construtor, sem apagar a versão original.
