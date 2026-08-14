# Amigo Secreto - Sistema em Java

Sistema para gerenciamento de brincadeiras de Amigo Secreto desenvolvido em Java. O projeto utiliza Programação Orientada a Objetos (POO), coleções (`List` e `Map`), tratamento de exceções customizadas e testes automatizados com JUnit 5.

## 🛠️ Tecnologias
* Java 17+
* Apache Maven
* JUnit 5
* IntelliJ IDEA

## 📋 Funcionalidades
* Cadastrar participantes e associar amigos sorteados.
* Enviar mensagens diretas, gerais e anônimas.
* Consultar mensagens e participantes.
* Lançamento de exceções customizadas (`AmigoInexistenteException` e `AmigoNaoSorteadoException`).

## 🏗️ Estrutura do Projeto

```text
AmigoSecreto/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   └── java/
    │       ├── Amigo.java
    │       ├── AmigoInexistenteException.java
    │       ├── AmigoNaoSorteadoException.java
    │       ├── Mensagem.java
    │       ├── MensagemParaAlguem.java
    │       ├── MensagemParaTodos.java
    │       ├── SistemaAmigo.java
    │       ├── SistemaAmigoMap.java
    │       ├── TestaSistemaAmigo.java
    │       └── TestaSistemaAmigoGUI.java
    └── test/
        └── java/

 Implementações
1. **SistemaAmigo**: Armazenamento usando `List<Amigo>`.
2. **SistemaAmigoMap**: Armazenamento otimizado usando `Map<String, Amigo>` (`HashMap`).

 Como Executar

 Pré-requisitos
* Java JDK 17+ e Maven.

 Passos
 1. Clonar repositório: `git clone https://github.com/seu-usuario/AmigoSecreto.git`
 2. Compilar: `mvn clean compile`
 3. Rodar testes JUnit: `mvn test`

👩‍💻 AUTORA

Desenvolvido por Victoria como parte das atividades da disciplina de Programação / Ciência da Computação - UFPB.
