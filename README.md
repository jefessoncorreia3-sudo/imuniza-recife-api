# 💉 Imuniza Recife - API de Gestão de Inventário e Agendamento

API REST desenvolvida em **Java 21** e **Spring Boot 3.2.5** para a modernização do sistema de inventário e agendamento de imunizantes, aplicando regras estritas de gestão de stock baseadas na lógica **FEFO** (*First Expired, First Out* — O que vence primeiro, sai primeiro).

---

## 🚀 Tecnologias Utilizadas

* **Java 21** (OpenJDK LTS)
* **Spring Boot 3.2.5**
* **Spring Data JPA / Hibernate**
* **Bean Validation** (`jakarta.validation`)
* **Lombok**
* **PostgreSQL** (Hospedado no Supabase)
* **Maven** (Gerenciador de Dependências)

---

## 📦 Arquitetura do Projeto

O projeto segue o padrão arquitetural em camadas, garantindo a separação de responsabilidades:
* `br.com.imunizarecife.api.domain`: Entidades JPA mapeadas para a base de dados (`Agendamento`, `Aplicacao`, `EstoqueUnidade`, `Imunizante`, `Lote`, `UnidadeSaude`).
* `br.com.imunizarecife.api.repository`: Interfaces de persistência com consultas customizadas (incluindo a query FEFO).
* `br.com.imunizarecife.api.service`: Camada de serviço contendo as regras de negócio e transações (`@Transactional`).
* `br.com.imunizarecife.api.controller`: Exposição dos endpoints REST e manipulador global de exceções (`@RestControllerAdvice`).
* `br.com.imunizarecife.api.dto`: Registos (`records`) imutáveis para transferência de dados e validação de entrada.

---

## ⚙️ Como Executar o Projeto

### Pré-requisitos
* Ter o **Java 21** instalado na máquina.
* Uma IDE compatível (recomenda-se o **IntelliJ IDEA**).
* Ligação à base de dados PostgreSQL configurada no Supabase.

### Passos para Executar
1. Clona o repositório ou abre a pasta raiz do projeto na tua IDE.
2. Configura as credenciais de acesso à base de dados no ficheiro `src/main/resources/application.properties`.
3. Executa a aplicação através do Maven Wrapper na linha de comandos:
   ```bash
   # No Linux / macOS
   ./mvnw spring-boot:run

   # No Windows (PowerShell)
   .\mvnw.cmd spring-boot:run