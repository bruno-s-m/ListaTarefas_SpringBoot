# API de Lista de Tarefas

Projeto final desenvolvido para a disciplina de Laboratório de Inovação IV.
Esta API REST permite gerenciar tarefas (criar, listar, atualizar e excluir) utilizando Spring Boot e MySQL.

## 🚀 Tecnologias Utilizadas

* **Java 21**
* **Spring Boot 3.x**
* **Spring Data JPA**
* **MySQL** (Banco de Dados)
* **Validation** (Para validação de dados)
* **Lombok** (Para redução de código boilerplate)
* **Maven** (Gerenciador de dependências)

## ⚙️ Configuração do Banco de Dados

O projeto está configurado para usar um banco de dados MySQL local.
Antes de rodar, certifique-se de que seu MySQL está rodando na porta **3306** e que as credenciais no arquivo `application.properties` estão corretas (ou ajuste conforme seu ambiente):

* **Banco:** `lista_tarefas` (será criado automaticamente se não existir)
* **Usuário:** `root`
* **Senha:** `SUA_SENHA`

## ▶️ Como Executar

1.  Clone ou extraia o projeto.
2.  Abra o terminal na pasta raiz do projeto.
3.  Execute o comando para baixar dependências e rodar:
    ```bash
    ./mvnw spring-boot:run
    ```
    *(Ou `java -jar target/listaTarefas-0.0.1-SNAPSHOT.jar` após o build)*

## 🔗 Endpoints da API

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| `POST` | `/tarefas` | Cria uma nova tarefa. Requer JSON no corpo (título obrigatório). |
| `GET` | `/tarefas` | Lista todas as tarefas cadastradas. |
| `PUT` | `/tarefas/{id}` | Atualiza uma tarefa existente (título, descrição, status). |
| `DELETE` | `/tarefas/{id}` | Exclui uma tarefa pelo ID. |
| `GET` | `/tarefas/resumo` | Retorna um DTO com a contagem de tarefas totais e concluídas. |

## 💻 Front-end

O projeto possui um front-end simples para testes.
Acesse: `http://localhost:8080/`
