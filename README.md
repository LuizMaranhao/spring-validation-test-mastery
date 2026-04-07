# 🚀 Spring Validation & Test Mastery

Este repositório apresenta uma implementação avançada de API REST utilizando **Java 21** e **Spring Boot 3.5**, focada em garantir a integridade dos dados através de **Bean Validation** e a confiabilidade do sistema via **Testes Automatizados**.

---

### 🛠️ Tecnologias e Ferramentas
* **Java 21**: Versão LTS para máxima performance.
* **Spring Boot 3.5.x**: Backend ágil e produtivo.
* **Spring Validation**: Regras de validação customizadas (ex: nome com min. 3 caracteres).
* **SpringDoc OpenAPI**: Documentação interativa via Swagger UI.
* **JUnit 5 & Mockito**: Cobertura completa de testes unitários e de integração.

---

### 🏗️ Arquitetura e Clean Code
O projeto foi estruturado para seguir rigorosamente a separação de responsabilidades:

* **Controller**: Endpoints REST e integração Swagger.
* **Service**: Lógica de negócio e gestão de exceções customizadas.
* **Repository**: Abstração de persistência para facilitar o uso de Mocks.
* **Exception**: Tratamento global de erros para respostas padronizadas (HTTP 400/404).

---

### 🧪 Suíte de Testes
A qualidade do código é validada por diferentes tipos de testes:

* **Testes Unitários**: Validação da lógica do `UserService` com isolamento total via `@Mock`.
* **Testes de Integração**: Testes de ponta a ponta dos endpoints utilizando `MockMvc`.
* **Validação de Inputs**: Verificação automática de erros de cliente (400 Bad Request).

> **Dica:** Para executar todos os testes no IntelliJ, clique com o botão direito na pasta `src/test/java` e selecione **"Run 'All Tests'"**.

---

### 📖 Documentação (Swagger)
Teste a API diretamente pelo navegador:
👉 `http://localhost:8080/swagger-ui/index.html`

---

### 🚀 Como Configurar
```bash
# 1. Clone este novo repositório
git clone [https://github.com/LuizMaranhao/spring-validation-test-mastery.git](https://github.com/LuizMaranhao/spring-validation-test-mastery.git)

# 2. Inicialize o Git localmente
git init

# 3. Vincule ao repositório remoto correto
git remote add origin [https://github.com/LuizMaranhao/spring-validation-test-mastery.git](https://github.com/LuizMaranhao/spring-validation-test-mastery.git)

# 4. Envie o código
git add .
git commit -m "feat: setup inicial do projeto de validação e testes"
git push -u origin main