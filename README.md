# 🅿️ Sistema de Gerenciamento de Estacionamento (Console App)

Este projeto foi desenvolvido como parte de um portfólio para demonstrar habilidades em **Programação Orientada a Objetos (POO)** em Java. O sistema simula a entrada e saída de veículos, realiza o cálculo de cobrança e gerencia a capacidade das vagas via console.

---

## 🚀 Tecnologias e Conceitos

| Categoria | Item | Demonstração |
| :--- | :--- | :--- |
| **Linguagem** | **Java SE (JDK 25)** | Utilização de recursos modernos da plataforma. |
| **POO** | **Encapsulamento** | Proteção dos dados via atributos privados e uso de Getters. |
| **POO** | **Composição/Agregação** | A classe `RegistroEstacionamento` "contém" uma instância de `Veiculo`. |
| **Estruturas** | **`ArrayList`** | Usado para gerenciar coleções de veículos ativos e o histórico completo de transações. |
| **API de Tempo** | **`java.time`** | Uso de **`LocalDateTime`** para registrar tempos exatos e **`Duration`** para calcular o tempo de permanência. |

---

## ⚙️ Estrutura do Código (Packages)

O projeto está organizado em pacotes para demonstrar boas práticas de separação de responsabilidades (SRP):

* `src/com/estacionamento/model/`: Contém as classes de **Entidades/Dados** (`Veiculo`, `RegistroEstacionamento`).
* `src/com/estacionamento/manager/`: Contém a classe de **Lógica de Negócio** (`Estacionamento`).
* `src/com/estacionamento/app/`: Contém a classe de **Inicialização e Interface do Console** (`SistemaEstacionamentoApp`).

---

## 💾 Instruções de Execução

1.  **Clone o Repositório:** `git clone [LINK_DO_SEU_REPOSITORIO]`
2.  **Abra no VS Code:** Abra a pasta `SistemaEstacionamento` no VS Code.
3.  **Execute:** Rode a classe principal (`SistemaEstacionamentoApp.java`).
4.  **Interação:** Use o menu do console para registrar entradas, saídas e verificar o status das vagas.

---

## ✨ Funcionalidades e Regras de Negócio

O sistema opera com as seguintes regras:

* **Capacidade:** O estacionamento é inicializado com **10 vagas** (capacidade máxima configurável).
* **Tarifa Padrão:** O valor cobrado é de **R$ 15,00 por hora**.
* **Cálculo:** O cálculo é feito por **hora cheia** (o tempo é sempre arredondado para cima). Ex: 5 minutos ou 1 hora e 1 minuto serão cobrados como 2 horas.
* **Registro:** O sistema gerencia uma lista de **registros ativos** (carros presentes) e um **histórico completo** de todas as transações (carros que já saíram).

---

## 🗺️ Diagrama de Classes (UML Simples)

Este diagrama mostra as classes e seus relacionamentos:


**Observação:**
* A seta de `RegistroEstacionamento` para `Veiculo` representa **Composição**.
* A seta de `Estacionamento` para `RegistroEstacionamento` representa que a classe `Estacionamento` gerencia uma lista (`ArrayList`) de objetos `RegistroEstacionamento`.