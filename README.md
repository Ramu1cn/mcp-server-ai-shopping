# Local MCP Server – Spring Boot + Spring AI + MongoDB

A fully functional, production-ready **Model Context Protocol (MCP)** server that runs 100% locally. Built with Spring Boot, Spring AI, Spring MCP, and MongoDB. Works out of the box with **Claude Desktop**, Cursor, Windsurf, and any other MCP-compatible client.

[![Java 21](https://img.shields.io/badge/Java-21%2B-blue)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.3%2B-6DB33F?logo=springboot)](https://spring.io/projects/spring-boot)
[![Spring AI](https://img.shields.io/badge/Spring_AI-latest-6DB33F?logo=spring)](https://spring.io/projects/spring-ai)
[![MongoDB](https://img.shields.io/badge/MongoDB-7%2B-47A248?logo=mongodb)](https://www.mongodb.com/)
[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](https://opensource.org/licenses/MIT)

## Features

- Full MCP 1.0 specification compliance
- Runs completely locally – no internet required after setup
- Instant integration with **Claude Desktop**
- Supports any LLM through Spring AI (Anthropic, OpenAI, Ollama, Groq, Azure OpenAI, etc.)
- Persistent tool state and conversation history in MongoDB
- Hot-reloadable tools (no restart needed)
- Secure by default (localhost only)


## Prerequisites

- Java 21 or higher
- MongoDB running locally (`mongodb://localhost:27017`) or use embedded mode
- (Recommended) Claude Desktop for instant testing
