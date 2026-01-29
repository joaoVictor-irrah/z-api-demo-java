# 🇧🇷 Demo de Integração com Z-API (WhatsApp) usando Spring Boot + Clean Architecture

## Visão Geral

Este projeto é uma **demo de integração com a [Z-API](https://z-api.io/)**, uma API para WhatsApp, construída com **Spring Boot** seguindo o padrão de **Clean Architecture**.

A aplicação expõe endpoints simples para:

- Obter o **QR Code** de conexão da instância;
- **Desconectar** a instância;
- Obter **dados do dispositivo** conectado;
- Enviar mensagens de **texto**, **imagem** e **vídeo** via WhatsApp.

O projeto usa **SQLite** como banco de dados local, com uma tabela `chats` para armazenar informações básicas de contatos/conversas.

---

## Tecnologias Utilizadas

- **Java 17+**
- **Spring Boot 3.4.x**
- **Spring Data JPA**
- **WebClient** (chamadas HTTP reativas)
- **Z-API** (integração com WhatsApp)
- **SQLite** (banco de dados local)
- **Lombok** (redução de boilerplate)
- **Maven** (gerenciamento de dependências)
- Arquitetura em camadas (**Clean Architecture**)

---

## Arquitetura (Clean Architecture)

A estrutura segue uma separação clara de responsabilidades:

### Domain

- `entities/` – Entidades de domínio (ex.: `Chat`)
- `repositories/` – Interfaces de repositórios
- `usecases/` – Casos de uso (interactors)
  - `messages/` – Envio de texto, imagem e vídeo
  - `chats/` – Consulta de chats
  - `instance/` – Operações da instância (QR Code, desconectar, dados do dispositivo)

### Data

- `config/` – Configuração da Z-API
- `services/` – Serviço HTTP para comunicação com Z-API
- Os repositórios são implementados via **Spring Data JPA**

### Presentation

- `controllers/` – Controllers REST (Spring MVC)
  - `MessagesController`
  - `ChatsController`
  - `InstanceController`

---

## Endpoints Disponíveis

### Messages (envio de mensagens)

Base path: `/messages`

- `POST /messages/send-text`  
  Envia uma mensagem de texto.
  ```json
  {
    "phone": "5511999999999",
    "message": "Olá, mundo!"
  }
  ```

- `POST /messages/send-image`  
  Envia uma mensagem de imagem (com URL).
  ```json
  {
    "phone": "5511999999999",
    "image": "https://example.com/image.jpg",
    "caption": "Legenda da imagem"
  }
  ```

- `POST /messages/send-video`  
  Envia uma mensagem de vídeo (com URL).
  ```json
  {
    "phone": "5511999999999",
    "video": "https://example.com/video.mp4",
    "caption": "Legenda do vídeo"
  }
  ```

### Chats

Base path: `/chats`

- `GET /chats/get-chats`  
  Retorna a lista de chats armazenados na tabela `chats` (demo).

### Instance (instância Z-API / dispositivo)

Base path: `/instance`

- `GET /instance/me`  
  Retorna dados do dispositivo/instância conectada.

- `GET /instance/disconnect`  
  Desconecta a instância do WhatsApp.

- `GET /instance/qr-code`  
  Retorna o QR Code para conectar o dispositivo ao WhatsApp.

---

## Banco de Dados

O projeto utiliza **SQLite** com uma tabela principal:

### Tabela `chats`

| Coluna  | Tipo   | Descrição                                    |
| ------- | ------ | -------------------------------------------- |
| `id`    | STRING | UUID - chave primária                        |
| `name`  | STRING | Nome do contato/chat                         |
| `phone` | STRING | Telefone (formato internacional recomendado) |
| `lid`   | STRING | Identificador lógico usado pela integração   |

O banco é inicializado automaticamente na primeira execução, criando o arquivo `database.sqlite` na raiz do projeto via JPA/Hibernate.

---

## Pré-requisitos

- **Java 17+** (JDK instalado)
- **Maven** (para build e dependências)
- Conta/configuração válida na **Z-API** (instanceToken, instanceId, clientToken)

---

## Instalação

```bash
# Clonar o repositório (se aplicável)
git clone <repository-url>
cd z-api-demo-java

# Compilar o projeto
mvn clean install
```

---

## Configuração

1. Copie o arquivo `.env.example` e renomeie para `.env` (ou configure as variáveis de ambiente):

```bash
cp .env.example .env
```

2. Edite o arquivo `.env` ou configure as variáveis de ambiente:

```env
Z_API_INSTANCE_ID=seu_instance_id
Z_API_INSTANCE_TOKEN=seu_instance_token
Z_API_CLIENT_TOKEN=seu_client_token
```

3. No Linux/macOS, exporte as variáveis:

```bash
export Z_API_INSTANCE_ID=seu_instance_id
export Z_API_INSTANCE_TOKEN=seu_instance_token
export Z_API_CLIENT_TOKEN=seu_client_token
```

4. No Windows (CMD):

```cmd
set Z_API_INSTANCE_ID=seu_instance_id
set Z_API_INSTANCE_TOKEN=seu_instance_token
set Z_API_CLIENT_TOKEN=seu_client_token
```

Ou edite diretamente o `src/main/resources/application.properties` (não recomendado para produção).

---

## Execução do Projeto

```bash
# Desenvolvimento
mvn spring-boot:run

# Ou executar o JAR compilado
mvn clean package
java -jar target/z-api-demo-java-1.0.0.jar
```

O servidor será iniciado na porta **3000** por padrão: `http://localhost:3000`

---

## Fluxo Básico de Uso

1. **Obter QR Code**
   - Chamar `GET http://localhost:3000/instance/qr-code`
   - Escanear o QR Code com o WhatsApp do dispositivo.

2. **Verificar dispositivo conectado**
   - Chamar `GET http://localhost:3000/instance/me`.

3. **Enviar mensagens**
   - `POST http://localhost:3000/messages/send-text` para texto
   - `POST http://localhost:3000/messages/send-image` para imagem
   - `POST http://localhost:3000/messages/send-video` para vídeo

4. **Consultar chats (demo)**
   - `GET http://localhost:3000/chats/get-chats` para listar os registros da tabela `chats`.

5. **Desconectar instância**
   - `GET http://localhost:3000/instance/disconnect`.

---

## Estrutura de Pastas

```
src/main/java/com/example/zapidemo/
├── domain/
│   ├── entities/
│   │   └── Chat.java
│   ├── repositories/
│   │   └── ChatRepository.java
│   └── usecases/
│       ├── messages/
│       │   ├── SendTextUseCase.java
│       │   ├── SendImageUseCase.java
│       │   └── SendVideoUseCase.java
│       ├── chats/
│       │   └── GetChatsUseCase.java
│       └── instance/
│           ├── GetMeUseCase.java
│           ├── DisconnectUseCase.java
│           └── GetQrCodeUseCase.java
├── data/
│   ├── config/
│   │   └── ZApiConfig.java
│   └── services/
│       └── ZApiHttpService.java
├── presentation/
│   └── controllers/
│       ├── MessagesController.java
│       ├── ChatsController.java
│       └── InstanceController.java
└── ZApiDemoApplication.java
```

---

## Observações

- Esta é uma **demo**: os casos de uso e integrações com Z-API podem ser simples e focados apenas em ilustrar o fluxo.
- A arquitetura foi pensada para facilitar a evolução, testes e integração com mais ferramentas.
- Este projeto é uma **port** do projeto original em NestJS/TypeScript para Java/Spring Boot.

---

# 🇺🇸 Z-API (WhatsApp) Integration Demo using Spring Boot + Clean Architecture

## Overview

This project is a **demo integration with [Z-API](https://z-api.io/)**, a WhatsApp API, built with **Spring Boot** following the **Clean Architecture** pattern.

The application exposes simple endpoints to:

- Get the instance connection **QR Code**;
- **Disconnect** the instance;
- Get **device information** of the connected WhatsApp;
- Send basic **text**, **image** and **video** messages via WhatsApp.

The project uses **SQLite** as a local database with a `chats` table to store basic contact/chat information.

---

## Tech Stack

- **Java 17+**
- **Spring Boot 3.2.x**
- **Spring Data JPA**
- **WebClient** (reactive HTTP calls)
- **Z-API** (WhatsApp integration)
- **SQLite** (local database)
- **Lombok** (boilerplate reduction)
- **Maven** (dependency management)
- Layered structure using **Clean Architecture**

---

## Architecture (Clean Architecture)

The project structure follows clear separation of concerns:

### Domain

- `entities/` – Domain entities (e.g., `Chat`)
- `repositories/` – Repository interfaces
- `usecases/` – Use cases (interactors)
  - `messages/` – Send text, image, video
  - `chats/` – Fetch chats
  - `instance/` – Instance operations (QR Code, disconnect, device data)

### Data

- `config/` – Z-API configuration
- `services/` – HTTP service for Z-API communication
- Repositories are implemented via **Spring Data JPA**

### Presentation

- `controllers/` – REST controllers (Spring MVC)
  - `MessagesController`
  - `ChatsController`
  - `InstanceController`

---

## Available Endpoints

### Messages

Base path: `/messages`

- `POST /messages/send-text`  
  Sends a text message.
  ```json
  {
    "phone": "5511999999999",
    "message": "Hello, world!"
  }
  ```

- `POST /messages/send-image`  
  Sends an image message (via URL).
  ```json
  {
    "phone": "5511999999999",
    "image": "https://example.com/image.jpg",
    "caption": "Image caption"
  }
  ```

- `POST /messages/send-video`  
  Sends a video message (via URL).
  ```json
  {
    "phone": "5511999999999",
    "video": "https://example.com/video.mp4",
    "caption": "Video caption"
  }
  ```

### Chats

Base path: `/chats`

- `GET /chats/get-chats`  
  Returns the list of chats stored in the `chats` table (demo).

### Instance (Z-API / device)

Base path: `/instance`

- `GET /instance/me`  
  Returns information about the connected device/instance.

- `GET /instance/disconnect`  
  Disconnects the WhatsApp instance.

- `GET /instance/qr-code`  
  Returns the QR Code for pairing the WhatsApp device.

---

## Database

The project uses **SQLite** with a main table:

### Table `chats`

| Column  | Type   | Description                                     |
| ------- | ------ | ----------------------------------------------- |
| `id`    | STRING | UUID - primary key                              |
| `name`  | STRING | Contact/chat name                               |
| `phone` | STRING | Phone number (international format recommended) |
| `lid`   | STRING | Logical identifier used by the integration      |

The database is initialized automatically at startup, creating the `database.sqlite` file at the project root via JPA/Hibernate and ensuring the `chats` table exists.

---

## Requirements

- **Java 17+** (JDK installed)
- **Maven** (for build and dependencies)
- A valid **Z-API** account/configuration (instanceToken, instanceId, clientToken)

---

## Installation

```bash
# Clone the repository (if applicable)
git clone <repository-url>
cd z-api-demo-java

# Build the project
mvn clean install
```

---

## Configuration

1. Copy `.env.example` and rename to `.env` (or configure environment variables):

```bash
cp .env.example .env
```

2. Edit the `.env` file or set environment variables:

```env
Z_API_INSTANCE_ID=your_instance_id
Z_API_INSTANCE_TOKEN=your_instance_token
Z_API_CLIENT_TOKEN=your_client_token
```

3. On Linux/macOS, export the variables:

```bash
export Z_API_INSTANCE_ID=your_instance_id
export Z_API_INSTANCE_TOKEN=your_instance_token
export Z_API_CLIENT_TOKEN=your_client_token
```

4. On Windows (CMD):

```cmd
set Z_API_INSTANCE_ID=your_instance_id
set Z_API_INSTANCE_TOKEN=your_instance_token
set Z_API_CLIENT_TOKEN=your_client_token
```

Or edit `src/main/resources/application.properties` directly (not recommended for production).

---

## Running the Project

```bash
# Development
mvn spring-boot:run

# Or run the compiled JAR
mvn clean package
java -jar target/z-api-demo-java-1.0.0.jar
```

The server will start on port **3000** by default: `http://localhost:3000`

---

## Basic Usage Flow

1. **Get QR Code**
   - Call `GET http://localhost:3000/instance/qr-code`
   - Scan the QR Code with your WhatsApp app.

2. **Check connected device**
   - Call `GET http://localhost:3000/instance/me`.

3. **Send messages**
   - `POST http://localhost:3000/messages/send-text` for text
   - `POST http://localhost:3000/messages/send-image` for image
   - `POST http://localhost:3000/messages/send-video` for video

4. **Query chats (demo)**
   - `GET http://localhost:3000/chats/get-chats` to list records from the `chats` table.

5. **Disconnect instance**
   - Call `GET http://localhost:3000/instance/disconnect`.

---

## Folder Structure

```
src/main/java/com/example/zapidemo/
├── domain/
│   ├── entities/
│   │   └── Chat.java
│   ├── repositories/
│   │   └── ChatRepository.java
│   └── usecases/
│       ├── messages/
│       │   ├── SendTextUseCase.java
│       │   ├── SendImageUseCase.java
│       │   └── SendVideoUseCase.java
│       ├── chats/
│       │   └── GetChatsUseCase.java
│       └── instance/
│           ├── GetMeUseCase.java
│           ├── DisconnectUseCase.java
│           └── GetQrCodeUseCase.java
├── data/
│   ├── config/
│   │   └── ZApiConfig.java
│   └── services/
│       └── ZApiHttpService.java
├── presentation/
│   └── controllers/
│       ├── MessagesController.java
│       ├── ChatsController.java
│       └── InstanceController.java
└── ZApiDemoApplication.java
```

---

## Notes

- This is a **demo**: use cases and Z-API integrations are intentionally kept simple to illustrate the flow.
- The architecture is designed to be easily extendable, testable and to allow integration with other tools.
- This project is a **port** of the original NestJS/TypeScript project to Java/Spring Boot.

---

## License

MIT

---

## Author

JoaoMadeiraxyz

---

## Contributing

Pull requests are welcome. For major changes, please open an issue first to discuss what you would like to change.
