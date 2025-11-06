# 🍺 Beer Stock API Tests

> Projeto de testes unitários para uma API REST de gerenciamento de estoques de cerveja, desenvolvido em **Spring Boot**, com foco em boas práticas de **JUnit 5**, **Mockito** e **TDD (Test-Driven Development)**.

---

## 📘 Descrição do Desafio

Neste Labs, você irá aprender a testar, unitariamente, uma API REST para o gerenciamento de estoques de cerveja.  
O objetivo é validar funcionalidades do sistema através de **testes automatizados** e consolidar o entendimento sobre os conceitos de **Testes Unitários** e **TDD (Test-Driven Development)**.

Você também aprenderá a desenvolver novas funcionalidades guiadas por testes e compreenderá como garantir a qualidade do código através da automação dos testes.

---

## 🎯 Objetivos de Aprendizagem

- Entender o propósito e os benefícios dos testes unitários.  
- Conhecer e aplicar os principais frameworks de teste (JUnit e Mockito).  
- Criar testes unitários para validar funcionalidades básicas da API:  
  - Criação de cervejas  
  - Listagem de cervejas  
  - Consulta por nome  
  - Exclusão de cervejas  
- Aplicar práticas de **TDD** em duas funcionalidades adicionais da API.  
- Organizar o código de forma modular e orientada a testes.

---

## ⚙️ Tecnologias Utilizadas

- **Java 17+**  
- **Spring Boot 3+**  
- **JUnit 5**  
- **Mockito**  
- **Maven**  
- **Lombok**  
- **Postman (para testes manuais complementares)**  

---

## 🧩 Estrutura do Projeto

```
beer-stock-api-tests/
├── src/
│   ├── main/
│   │   └── java/com/rafaelsv9/beerstock/
│   │       ├── Beer.java
│   │       ├── BeerController.java
│   │       ├── BeerService.java
│   │       └── BeerRepository.java
│   └── test/
│       └── java/com/rafaelsv9/beerstock/
│           ├── BeerServiceTest.java
│           ├── BeerControllerTest.java
│           └── BeerRepositoryTest.java
├── pom.xml
├── README.md
└── LICENSE
```

---

## 🚀 Como Executar o Projeto

1. Clone o repositório:  
   ```bash
   git clone https://github.com/RafaelSV9/beer-stock-api-tests.git
   ```

2. Importe o projeto em sua IDE (IntelliJ, Eclipse, VS Code).  

3. Execute os testes:  
   ```bash
   mvn test
   ```

4. Verifique o relatório dos testes e resultados no console.  

---

## 🧪 Exemplo de TDD

1. Escreva um teste que falha (`Red`).  
2. Implemente o código mínimo para passar o teste (`Green`).  
3. Refatore o código mantendo o teste passando (`Refactor`).  

Exemplo: adicionar validação de estoque máximo.  

---

## 🧠 Conceitos Importantes

- **TDD (Test Driven Development):** técnica onde o código é escrito guiado pelos testes.  
- **JUnit 5:** framework base para criação de testes unitários em Java.  
- **Mockito:** biblioteca para criação de mocks e simulação de dependências externas.  
- **Cobertura de Testes:** mede o quanto do código foi executado durante os testes.  

---

## ✍️ Autor

**Rafael dos Santos Vicente**  
Bootcamp Java & QA Developer | Eng. de Software  
GitHub: [RafaelSV9](https://github.com/RafaelSV9)  
LinkedIn: [linkedin.com/in/rafaelsv9](https://www.linkedin.com/in/rafaelsv9/)

---

## 📄 Licença

Este projeto está licenciado sob a licença MIT — veja o arquivo [LICENSE](LICENSE) para mais detalhes.