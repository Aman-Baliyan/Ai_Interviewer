# 🧠 AI Interviewer – Backend

This is the **backend service** of the **AI Interviewer Application**, built using **Spring Boot** and powered by **Google Vertex AI (Gemini)**.  
It enables **real-time AI interviews**, **resume parsing**, and **performance scoring**, communicating with the frontend via **WebSocket**.

---

## 🚀 Features

- 🧾 **Resume Analysis** – Scans and summarizes the candidate’s resume before the interview starts.  
- 💬 **WebSocket Communication** – Real-time Q&A interaction between the user and the AI interviewer.  
- 🤖 **AI-Powered Question Generation** – Uses **Vertex AI Gemini 1.5 Pro** to generate context-aware interview questions.  
- 📊 **Performance Scoring** – Evaluates answers and generates a final performance score.  
- 🔐 **Environment-Based Configuration** – Secure configuration using environment variables for credentials.

---

## 🏗 Tech Stack

| Layer | Technology |
|:------|:------------|
| Backend Framework | Spring Boot |
| AI Platform | Google Vertex AI (Gemini 1.5 Pro) |
| Communication | WebSocket |
| Build Tool | Maven |
| Language | Java 17+ |

---

## ⚙️ Configuration

Set up your `application.properties` file:

```properties
spring.application.name=Ai_Interviewer
spring.ai.vertex.ai.gemini.model=gemini-1.5-pro
spring.ai.vertex.ai.gemini.project-id=springai-466204
spring.ai.vertex.ai.gemini.location=us-central1
spring.ai.vertex.ai.credentials.location=${VERTEX_CREDENTIALS_PATH}
