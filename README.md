# AI Resume & Job Match Assistant

Java Full Stack + GenAI project by Vamsi Krishna.

Upload a resume and a job description. The app extracts skills, computes a match score, lists missing skills, and generates interview questions using an LLM API.

## Stack
- Java 17, Spring Boot 3, Spring Web, Spring Data JPA
- PostgreSQL (pgvector ready for embeddings / RAG)
- React frontend (planned)
- OpenAI / Claude API via Spring AI (planned)
- Docker

## Features
- [x] REST API skeleton
- [x] Resume / job-description match endpoint (rule-based v1)
- [ ] PDF resume upload + text extraction
- [ ] Embeddings + RAG search over resume chunks
- [ ] LLM match analysis + interview questions
- [ ] React UI + live demo

## Architecture
React -> Spring Boot REST -> Match Service -> PostgreSQL/pgvector + LLM API

## v2 Update
- [x] PDF resume upload + text extraction with Apache PDFBox (`POST /api/resume/upload`)
- [x] Simple frontend in `frontend/index.html` (PDF file input, resume and job description textareas, Check Match button calling `POST http://localhost:8080/api/match`)
- Next: LLM configuration for match analysis and interview questions

## Local LLM with Ollama (no API key)
This project uses [Ollama](https://ollama.com) for local LLM analysis, so there is no API key and no billing.

1. Install Ollama from https://ollama.com/download
2. Pull the model:

   ```bash
   ollama pull llama3.1
   ```

3. Start the Ollama server:

   ```bash
   ollama serve
   ```

`OllamaService` calls `POST http://localhost:11434/api/generate` with model `llama3.1` and `stream: false`, prompting the model to compare the resume and job description and return a match summary, missing skills, and interview questions.

Configuration in `src/main/resources/application.properties`:

```properties
ollama.base-url=http://localhost:11434
ollama.model=llama3.1
```
