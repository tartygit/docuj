# Ollama-Docling-Faiss Application Walkthrough

This document provides a comprehensive walkthrough of the Ollama-Docling-Faiss application, a conversational GenAI system designed to answer questions based on user-uploaded documents.

## 1. Application Architecture

The application is built using Spring Boot and follows a standard three-tier architecture, consisting of controllers, services, and models. It leverages Spring AI for interacting with the Ollama language model and is intended to use Faiss for efficient similarity searches on document embeddings.

### 1.1. Controllers

The application exposes its functionality through two REST controllers:

- **`DocumentController`**: This controller handles the uploading of documents. It exposes a single endpoint, `/api/documents/upload`, which accepts a multipart file, extracts its text content using the `DocumentService`, and is intended to store the text embeddings using the `FaissService`.

- **`QueryController`**: This controller is responsible for handling user queries. It has two endpoints:
    - `/api/search`: This endpoint is intended to perform a similarity search for documents relevant to a given query. It is currently not implemented.
    - `/api/query`: This endpoint takes a user's query, retrieves a context (currently a placeholder), and then uses the `OllamaService` to generate a conversational response.

### 1.2. Services

The core logic of the application is encapsulated in three services:

- **`DocumentService`**: This service is responsible for extracting text from uploaded documents. It uses the Apache Tika library to parse various file formats, including PDF and Microsoft Office documents.

- **`FaissService`**: This service is intended to handle the storage and retrieval of vector embeddings using a Faiss vector store. The current implementation is a placeholder, with the core logic for storing and searching embeddings commented out. This is the main part of the application that needs to be completed.

- **`OllamaService`**: This service interacts with the Ollama language model to generate responses. It takes a user query and a context, constructs a prompt, and then streams the response from the Ollama model.

### 1.3. Models

The application uses a simple `QueryRequest` model to represent a user's query. This class is a plain old Java object (POJO) with a single `query` field.

## 2. How to Run the Application

The application is containerized using Docker and can be run with Docker Compose. This will start the application itself, as well as an Ollama service that the application depends on.

### Prerequisites

- Docker
- Docker Compose
- Java 17
- Maven

### Running the Application

1. **Build the application:**

   Before running the application with Docker Compose, you need to build the Spring Boot application using Maven:

   ```bash
   ./mvnw clean install
   ```

2. **Start the services:**

   Once the application is built, you can start the application and the Ollama service using Docker Compose:

   ```bash
   docker-compose up --build
   ```

   This command will build the Docker image for the application and start both the `app` and `ollama` services. The application will be available on port 8080.


## 3. API Interaction

Once the application is running, you can interact with it using `curl` or any other API client.

### Uploading a Document

To upload a document, you can send a POST request to the `/api/documents/upload` endpoint with a multipart form data file:

```bash
curl -X POST -F "file=@example.txt" http://localhost:8080/api/documents/upload
```

This will upload the `example.txt` file to the application, which will then extract the text content from the file.

### Sending a Query

To send a query to the application, you can send a POST request to the `/api/query` endpoint with a JSON payload containing your query:

```bash
curl -X POST -H "Content-Type: application/json" -d '{"query": "What is this document about?"}' http://localhost:8080/api/query
```

The application will then use the Ollama service to generate a response based on your query and the (currently placeholder) context.


## 4. Application's Status

The application is in a partially implemented state. Here's a summary of what works and what needs to be done:

### What Works

-   **Document Uploading**: The application can successfully upload files through the `/api/documents/upload` endpoint.
-   **Text Extraction**: The `DocumentService` can extract text from uploaded documents using Apache Tika.
-   **Query Processing**: The `/api/query` endpoint can process user queries and generate responses using the `OllamaService`.

### What is Incomplete

-   **Faiss Integration**: The core of the application's functionality, the Faiss integration, is not complete. The `FaissService` is a placeholder, and the logic for storing and searching for document embeddings is commented out.
-   **Search Endpoint**: The `/api/search` endpoint is not implemented.

### Next Steps

To make the application fully functional, the following steps are required:

1.  **Add Faiss Dependency**: The `pom.xml` file needs to be updated to include the necessary Spring AI Faiss dependency.
2.  **Implement `FaissService`**: The `FaissService` needs to be implemented to handle the storage and retrieval of vector embeddings. This will involve uncommenting the existing code and injecting the `VectorStore` and `EmbeddingClient` beans.
3.  **Integrate `FaissService`**: The `DocumentController` and `QueryController` need to be updated to use the `FaissService` to store document embeddings and retrieve context for user queries.
4.  **Implement Search Endpoint**: The `/api/search` endpoint in the `QueryController` should be implemented to perform similarity searches using the `FaissService`.
