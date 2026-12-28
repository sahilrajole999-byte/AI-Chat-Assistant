# AI Chat Assistant

An AI-powered chatbot backend developed using Java, Spring Boot, Spring AI and Ollama. It accepts user questions through REST APIs and generates AI-based responses using a locally running language model.

## Technologies Used

- Java 21
- Spring Boot
- Spring AI
- Ollama
- Qwen 2.5 (0.5B)
- Maven
- Postman

## Features

- AI-generated responses to user questions.
- REST API integration using GET and POST methods.
- JSON-based request and response handling.
- Local AI model integration using Ollama.
- Separate Controller and Service layers.

## API Endpoints

### GET API

`GET http://localhost:8081/ai/chat?question=What%20is%20Java`

### POST API

`POST http://localhost:8081/ai/chat`

Request Body:

```json
{
  "question": "What is Java?"
}
```

Example Response:

```json
{
  "answer": "Java is a programming language..."
}
```

## Setup Instructions

1. Install Java 21.
2. Install IntelliJ IDEA.
3. Install Ollama.
4. Download the model:

   `ollama pull qwen2.5:0.5b`

5. Clone this repository.
6. Open the project in IntelliJ IDEA.
7. Start Ollama.
8. Run `AiAssistantApplication.java`.
9. Test the APIs using Postman.

## Application Configuration

- Server Port: `8081`
- Ollama URL: `http://localhost:11434`
- Model: `qwen2.5:0.5b`

## Project Status

Backend implementation with GET and POST APIs completed. Exception handling and additional improvements are in progress.