# Adota+ — API de Gerenciamento de Adoções

API REST desenvolvida em Java e Spring Boot para gerenciar animais disponíveis para adoção, dados dos adotantes e solicitações de adoção.

O sistema permite cadastrar e consultar animais, registrar interessados e acompanhar o processo de adoção. Quando uma solicitação é aprovada, o animal relacionado passa automaticamente para o status **ADOTADO**.

## Interface da aplicação

Este repositório contém o back-end do projeto.

A interface desktop desenvolvida em JavaFX está disponível em:

🔗 [Adota+ JavaFX](https://github.com/gabyrodriguescunha-ui/AdotaMaisJavaFX)

## Funcionalidades

### Animais

- Cadastro de animais;
- Listagem dos animais cadastrados;
- Consulta de animal por ID;
- Atualização das informações;
- Exclusão de animais;
- Controle do status de adoção;
- Registro de espécie, raça, idade, sexo e porte;
- Armazenamento da descrição, localização e URL da foto.

### Adotantes

- Cadastro de adotantes;
- Listagem dos adotantes;
- Consulta por ID;
- Atualização dos dados;
- Exclusão de adotantes;
- Verificação de CPF e e-mail;
- Prevenção de cadastros duplicados.

### Solicitações de adoção

- Criação de solicitações;
- Associação entre adotante e animal;
- Listagem das solicitações;
- Consulta por ID;
- Atualização do status;
- Exclusão de solicitações;
- Cadastro automático do adotante durante uma solicitação;
- Busca de adotante existente por CPF ou e-mail;
- Alteração automática do animal para `ADOTADO` quando a solicitação é aprovada.

## Regra principal da adoção

Ao atualizar uma solicitação para o status:

```text
APROVADA
```

a API também altera automaticamente o status do animal relacionado para:

```text
ADOTADO
```

Essa regra mantém os dados da solicitação e do animal sincronizados.

## Tecnologias

- Java 17;
- Spring Boot 4;
- Spring Web MVC;
- Spring Data JPA;
- Hibernate;
- PostgreSQL;
- Maven;
- Lombok;
- Springdoc OpenAPI;
- Swagger UI;
- Git e GitHub.

## Arquitetura

O projeto utiliza uma arquitetura organizada em camadas:

```text
Controller → Service → Repository → Banco de dados
```

- **Controller:** recebe e responde às requisições HTTP;
- **Service:** concentra regras de negócio e validações;
- **Repository:** realiza a comunicação com o PostgreSQL;
- **Model:** representa as entidades e os dados da aplicação;
- **Exception:** trata erros e padroniza as respostas da API.

## Entidades

### Animal

| Campo | Descrição |
|---|---|
| `id` | Identificador do animal |
| `nome` | Nome do animal |
| `raca` | Raça |
| `especie` | Espécie |
| `idade` | Idade |
| `sexo` | Sexo |
| `porte` | Porte |
| `descricao` | Informações adicionais |
| `status` | Situação da adoção |
| `localizacao` | Local onde o animal se encontra |
| `fotoURL` | Endereço da imagem |

### Adotante

| Campo | Descrição |
|---|---|
| `id` | Identificador do adotante |
| `nome` | Nome completo |
| `cpf` | CPF |
| `telefone` | Telefone para contato |
| `email` | E-mail |
| `endereco` | Endereço |

### Solicitação de adoção

| Campo | Descrição |
|---|---|
| `id` | Identificador da solicitação |
| `dataSolicitacao` | Data da solicitação |
| `status` | Situação do processo |
| `observacao` | Motivação ou informações adicionais |
| `animal` | Animal solicitado |
| `adotante` | Pessoa interessada |

## Endpoints

A aplicação é executada localmente em:

```text
http://localhost:8080
```

### Animais

| Método | Endpoint | Ação |
|---|---|---|
| `POST` | `/animal` | Cadastrar animal |
| `GET` | `/animal` | Listar animais |
| `GET` | `/animal/{id}` | Consultar animal por ID |
| `PUT` | `/animal/{id}` | Atualizar animal |
| `DELETE` | `/animal/{id}` | Excluir animal |

### Adotantes

| Método | Endpoint | Ação |
|---|---|---|
| `POST` | `/adotante` | Cadastrar adotante |
| `GET` | `/adotante` | Listar adotantes |
| `GET` | `/adotante/{id}` | Consultar adotante por ID |
| `PUT` | `/adotante/{id}` | Atualizar adotante |
| `DELETE` | `/adotante/{id}` | Excluir adotante |

### Solicitações de adoção

| Método | Endpoint | Ação |
|---|---|---|
| `POST` | `/solicitacao` | Criar solicitação |
| `GET` | `/solicitacao` | Listar solicitações |
| `GET` | `/solicitacao/{id}` | Consultar solicitação por ID |
| `PUT` | `/solicitacao/{id}` | Atualizar o status |
| `DELETE` | `/solicitacao/{id}` | Excluir solicitação |

## Exemplo de cadastro de animal

```json
{
  "nome": "Luna",
  "raca": "Sem raça definida",
  "especie": "Cachorro",
  "idade": 3,
  "sexo": "Fêmea",
  "porte": "Médio",
  "descricao": "Dócil, vacinada e sociável.",
  "status": "DISPONÍVEL",
  "localizacao": "Nova Friburgo - RJ",
  "fotoURL": "https://exemplo.com/luna.jpg"
}
```

## Exemplo de solicitação

```json
{
  "animalId": 1,
  "nomeInteressado": "Maria da Silva",
  "cpf": "12345678901",
  "email": "maria@email.com",
  "telefone": "22999999999",
  "motivacao": "Gostaria de oferecer um lar seguro para o animal."
}
```

## Atualização do status

Para aprovar uma solicitação:

```json
{
  "status": "APROVADA"
}
```

Envie o conteúdo para:

```text
PUT /solicitacao/{id}
```

## Documentação com Swagger

Com a aplicação em execução, acesse:

```text
http://localhost:8080/swagger-ui/index.html
```

A documentação OpenAPI em JSON fica disponível em:

```text
http://localhost:8080/v3/api-docs
```

## Estrutura do projeto

```text
src/
├── main/
│   ├── java/com/Grupo1/AdotaMais/
│   │   ├── controller/
│   │   │   ├── AdotanteController.java
│   │   │   ├── AnimalController.java
│   │   │   └── SolicitacaoAdocaoController.java
│   │   ├── exception/
│   │   │   ├── ErroDeValidacaoException.java
│   │   │   ├── GlobalHandler.java
│   │   │   ├── RecursoDuplicadoException.java
│   │   │   └── RecursoNaoEncontradoException.java
│   │   ├── model/
│   │   │   ├── Adotante.java
│   │   │   ├── Animal.java
│   │   │   └── SolicitacaoAdocao.java
│   │   ├── repository/
│   │   │   ├── AdotanteRepository.java
│   │   │   ├── AnimalRepository.java
│   │   │   └── SolicitacaoAdocaoRepository.java
│   │   ├── service/
│   │   │   ├── AdotanteService.java
│   │   │   ├── AnimalService.java
│   │   │   └── SolicitacaoAdocaoService.java
│   │   └── AdotaMaisApplication.java
│   └── resources/
│       └── application.properties
└── test/
```

## Como executar o projeto

### Pré-requisitos

Antes de começar, tenha instalado:

- Java 17;
- PostgreSQL;
- Git.

O projeto possui Maven Wrapper, portanto não é obrigatório instalar o Maven separadamente.

### Instalação

Clone o repositório:

```bash
git clone https://github.com/gabyrodriguescunha-ui/Adota-Mais.git
```

Entre na pasta:

```bash
cd Adota-Mais
```

Crie um banco PostgreSQL chamado:

```sql
CREATE DATABASE "AdotaMais";
```

Configure a conexão com o banco no arquivo:

```text
src/main/resources/application.properties
```

Exemplo:

```properties
spring.application.name=AdotaMais

spring.datasource.url=jdbc:postgresql://localhost:5432/AdotaMais
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

No Windows, execute:

```bash
mvnw.cmd spring-boot:run
```

No Linux ou macOS, execute:

```bash
./mvnw spring-boot:run
```

A API estará disponível em:

```text
http://localhost:8080
```

## Como executar os testes

No Windows:

```bash
mvnw.cmd test
```

No Linux ou macOS:

```bash
./mvnw test
```

## Gerar o arquivo executável

No Windows:

```bash
mvnw.cmd clean package
```

No Linux ou macOS:

```bash
./mvnw clean package
```

O arquivo `.jar` será gerado dentro da pasta:

```text
target/
```

Para executá-lo:

```bash
java -jar target/AdotaMais-0.0.1-SNAPSHOT.jar
```

## Observação

Este é um projeto educacional. Os animais, adotantes e solicitações utilizados durante os testes são fictícios.

## Autora

Desenvolvido por **Gabriela Rodrigues**.

- [Portfólio](https://portfolio-gabriela-rodrigues.netlify.app/)
- [GitHub](https://github.com/gabyrodriguescunha-ui)
- [LinkedIn](https://www.linkedin.com/in/gabriela-rodrigues-b7289119a/)
