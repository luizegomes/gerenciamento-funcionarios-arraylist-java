# 📌 Sistema de Cadastro e Gerenciamento de Funcionários em Java

Este projeto implementa um sistema simples de **cadastro e gerenciamento de funcionários** utilizando **Java** e **listas dinâmicas (ArrayList)**.  
O objetivo é praticar conceitos de **Programação Orientada a Objetos (POO)**, manipulação de coleções e boas práticas de encapsulamento.

---

## 🚀 Funcionalidades
- Registro de múltiplos funcionários com:
  - **ID** (único para cada funcionário)  
  - **Nome**  
  - **Salário**  
- Validação para evitar **IDs duplicados**.  
- Aplicação de **aumento salarial** com base em um percentual informado pelo usuário.  
- Exibição da lista completa de funcionários após as operações.  

---

## 🛠️ Estrutura do Projeto
- **`entities/Funcionarios.java`**  
  Classe que representa os funcionários, com atributos, construtores, getters/setters, método para aplicar aumento salarial e sobrescrita do método `toString()` para exibir os dados de forma legível.

- **`aplicattion/Array_Lista.java`**  
  Classe principal que:
  - Lê os dados via `Scanner`  
  - Armazena os funcionários em uma `ArrayList`  
  - Garante IDs únicos com o método `hasId()`  
  - Permite aplicar aumento salarial a partir do ID informado  
  - Exibe a lista final de funcionários  

---

## 📖 Exemplo de Uso
```text
Quantos funcionários serão registrados? 2

Funcionário #1:
Id: 1
Nome: Ana
Salário: 3000.00

Funcionário #2:
Id: 2
Nome: João
Salário: 4000.00

Insira o ID do funcionário que receberá o aumento salarial: 2
Insira a porcentagem: 10

Lista de funcionários:
1, Ana, 3000.00
2, João, 4400.00
