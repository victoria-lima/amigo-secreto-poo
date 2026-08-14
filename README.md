<h1 align="center">
  🎁 <br>
  Sistema de Amigo Secreto (POO)
</h1>
<p align="center">
  <b>Aplicação Java para gerenciamento de brincadeiras de Amigo Secreto com trocas de mensagens e testes automatizados.</b>
</p>

<p align="center">
  <a href="https://www.java.com/" target="_blank">
    <img src="https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=java&logoColor=white" alt="Java" />
  </a>
  <img src="https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white" alt="Maven" />
  <img src="https://img.shields.io/badge/JUnit-5-25A162?style=for-the-badge&logo=junit5&logoColor=white" alt="JUnit 5" />
  <img src="https://img.shields.io/badge/Status-Conclu%C3%ADdo-00C853?style=for-the-badge" alt="Status" />
  <img src="https://img.shields.io/badge/UFPB-DCX-0052CC?style=for-the-badge" alt="UFPB DCX" />
</p>

<p align="center">
  <a href="#sobre">💻 Sobre</a> &nbsp;•&nbsp;
  <a href="#funcionalidades">✨ Funcionalidades</a> &nbsp;•&nbsp;
  <a href="#tecnologias">🛠️ Tecnologias</a> &nbsp;•&nbsp;
  <a href="#estrutura">🏛️ Estrutura</a> &nbsp;•&nbsp;
  <a href="#pastas">📁 Pastas</a> &nbsp;•&nbsp;
  <a href="#execucao">🚀 Como Executar</a>
</p>

<a id="sobre"></a>
##
💻 Sobre o Projeto

O **Sistema de Amigo Secreto** é uma aplicação Java desenvolvida para gerenciar participantes, sorteios e troca de mensagens em brincadeiras de Amigo Secreto. O projeto foca no uso de **Coleções (`List` e `Map`)**, tratamento de exceções customizadas para garantir a consistência das regras do jogo e testes unitários.

> 🎯 **Objetivo:** Aplicar os pilares de **Programação Orientada a Objetos (POO)**, manipulação avançada de estruturas de dados em memória (`List<T>` vs `Map<K,V>`), criação de exceções personalizadas e automação de testes com **JUnit 5**.

<a id="funcionalidades"></a>
##
✨ Funcionalidades

- [x] **👥 Gestão de Participantes:** Cadastro de amigos e associação dos pares sorteados.
- [x] **💬 Troca de Mensagens:** Envio e consulta de mensagens diretas, para todos e anônimas.
- [x] **⚠️ Tratamento de Exceções:** Lançamento de exceções customizadas como `AmigoInexistenteException` e `AmigoNaoSorteadoException`.
- [x] **⚡ Implementações Duplas:** Suporte a armazenamento via `List` e otimizado via `Map` (`HashMap`).

<a id="tecnologias"></a>
##
🛠️ Tecnologias Utilizadas

- **Linguagem:** Java (JDK 17+)
- **Gerenciador de Dependências:** Apache Maven
- **Testes Unitários:** JUnit 5
- **IDE Recomendada:** IntelliJ IDEA
- **Controle de Versão:** Git & GitHub

<a id="estrutura"></a>
##
🏛️ Estrutura do Código

| Componente | Descrição / Responsabilidade |
| :--- | :--- |
| 📄 `Amigo` | **Modelo:** Armazena dados do participante e seu amigo sorteado. |
| ✉️ `Mensagem`, `MensagemParaAlguem`, `MensagemParaTodos` | **Polimorfismo:** Hierarquia de classes para controle de mensagens e destinatários. |
| ⚙️ `SistemaAmigo` / `SistemaAmigoMap` | **Regra de Negócio:** Implementações da lógica do sistema utilizando `List` e `Map`. |
| ⚠️ `AmigoInexistenteException` & `AmigoNaoSorteadoException` | **Exceções Customizadas:** Tratamento de erros específicos do domínio. |
| 🧪 `TestaSistemaAmigo` / `TestaSistemaAmigoGUI` | **Testes e Execução:** Suíte de validação e classes de teste da aplicação. |

<a id="pastas"></a>
##
📁 Estrutura de Pastas do Repositório

```text
AmigoSecreto/
├── pom.xml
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
```
👩‍💻 Autora

Desenvolvido por Victoria Lima como parte das atividades da disciplina de Programação / Ciência da Computação — UFPB.
