# 🤖 AI Autonomous API Testing Platform

An intelligent backend system that automatically:

✔ Reads OpenAPI specifications
✔ Generates test cases using AI
✔ Executes API calls
✔ Detects failures
✔ Explains root causes

---

## 🚀 Features

* AI-generated test scenarios
* Automatic API execution
* Failure diagnostics
* Local LLM integration (Ollama)
* Modular architecture
* Production-ready backend design

---

## 🧠 Architecture

Spec → Parser → AI Generator → Executor → Analyzer → Report

---

## 🛠 Tech Stack

* Java
* Spring Boot
* LangChain4j
* Ollama (Local LLM)
* OkHttp
* Maven

---

## ▶ Run Locally

```bash
# start AI model
ollama serve

# run app
Run AiTestingPlatformApplication.java
```

---

## 📌 Example API Calls

Generate tests:

```
/ai/generate?endpoint=/login&method=POST
```

Execute tests:

```
/run?path=/path/openapi.json&baseUrl=https://api.com
```

Analyze failures:

```
/analyze?path=/path/openapi.json&baseUrl=https://api.com
```

---

## 👨‍💻 Author

<Your Name>
