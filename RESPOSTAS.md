# Atividade: A Base dos Autobots

## Sete erros encontrados e corrigidos

### Erro 1: limite incorreto no laço da soma
- **Onde:** `GerenciadorAutobots.calcularEnergonTotal()`.
- **Boa prática violada:** correção de limites de coleção.
- **Correção:** troquei `i <= lista.size()` por `indice < autobots.size()`. O último índice válido é `size - 1`; com `<=`, o programa tentava acessar uma posição inexistente.

### Erro 2: comparação de Strings com `==`
- **Onde:** `GerenciadorAutobots.buscar(String nome)`.
- **Boa prática violada:** comparação de texto pelo conteúdo.
- **Correção:** usei `autobot.getNome().equals(nome)`, que encontra o texto mesmo quando ele está em outra instância de `String`.

### Erro 3: exceção silenciada
- **Onde:** `GerenciadorAutobots.reparar(Autobot autobot)`.
- **Boa prática violada:** tratamento explícito de exceções.
- **Correção:** removi o `catch` vazio. Energon negativo agora causa `IllegalArgumentException`, documentada com `@throws`, permitindo que o chamador saiba da falha.

### Erro 4: dados públicos sem encapsulamento
- **Onde:** campos de `Autobot`.
- **Boa prática violada:** encapsulamento.
- **Correção:** tornei os campos privados e forneci métodos de leitura. A alteração do Energon fica restrita à operação controlada de reparo.

### Erro 5: números mágicos
- **Onde:** `GerenciadorAutobots.classificar()` e `reparar()`.
- **Boa prática violada:** uso de constantes nomeadas.
- **Correção:** substituí os limites `500` e `200` e o acréscimo `100` por `ENERGON_PARA_ELITE`, `ENERGON_PARA_PADRAO` e `ENERGON_POR_REPARO`.

### Erro 6: nomes sem significado
- **Onde:** campos e variáveis das classes `Autobot`, `GerenciadorAutobots` e `Main`.
- **Boa prática violada:** nomenclatura clara.
- **Correção:** substituí abreviações como `n`, `e`, `a`, `i` e `ex` por nomes que indicam seu propósito, como `nome`, `energon`, `autobot`, `indice` e `totalEnergon`.

### Erro 7: documentação sem explicar intenção e regras
- **Onde:** Javadocs das classes e operações públicas.
- **Boa prática violada:** documentação útil (Javadoc).
- **Correção:** documentei o comportamento relevante, os valores de retorno e a condição que causa falha no reparo, incluindo `@param`, `@return` e `@throws` onde aplicável.

## Como executar

Com Java 17 ou superior, na pasta deste projeto:

```bash
mvn compile
java -cp target/classes com.cybertron.autobot.Main
```

## Saída esperada

```text
Energon total: 1350.0
Encontrado: Bumblebee
Energon do Ratchet: 280.0
Classificacao: PADRAO
```
