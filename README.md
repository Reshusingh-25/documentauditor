# Document Compliance Auditor

A Spring Boot web application that automates document compliance auditing. Users can upload PDF documents through a web dashboard, analyze them against compliance rules (via a Python AI/NLP backend or built-in mock service), and view detailed **PASS / FAIL / REVIEW** results with page-level evidence.

## Features
- **PDF Upload & Validation:** Upload compliance PDFs directly through the web dashboard or REST endpoint with `%PDF-` header verification.
- **Result Dashboard UI:** Displays overall compliance status, summary insights, and colour-coded **PASS / FAIL / REVIEW** count cards.
- **Detailed Findings Table:** Lists each checked rule along with its status badge, exact page number, and extracted text evidence.
- **REST Client & Mock Integration:** Pre-configured Java service layer capable of calling an external Python backend API, with a toggleable mock JSON mode for standalone Java testing.

## Tech Stack
- **Backend:** Java, Spring Boot (Web, Thymeleaf)
- **Frontend:** HTML5, Bootstrap 5, Thymeleaf
- **Build Tool:** Maven (`mvnw`)

## Project Structure
```text
src/main/java/documentauditor/
├── controller/
│   ├── AuditDashboardController.java   # Handles dashboard views & form uploads
│   └── AuditUploadController.java      # REST API endpoints & PDF validation
├── dto/
│   ├── AuditResultDTO.java             # Overall audit response model
│   └── FindingDTO.java                 # Individual rule finding model
├── service/
│   └── AuditClientService.java         # REST client & mock response handler
└── DocumentauditorApplication.java

src/main/resources/
├── templates/
│   └── dashboard.html                  # Result dashboard UI
└── application.properties              # Server & mock API configuration
```

## How to Run Locally

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/Reshusingh-25/documentauditor.git](https://github.com/Reshusingh-25/documentauditor.git)
   cd documentauditor
   ```

2. **Run the Spring Boot application:**
   - **Windows (PowerShell):**
     ```powershell
     .\mvnw.cmd spring-boot:run
     ```
   - **Linux / macOS:**
     ```bash
     ./mvnw spring-boot:run
     ```

3. **Open the Dashboard:**
   Visit `http://localhost:8080/dashboard` in your browser, upload a sample PDF, and click **Upload & Run Audit**.

## Switching Between Mock & Real Python Backend
By default, the application runs with mock JSON data so it works independently without the Python server. To connect the live Python backend, update `src/main/resources/application.properties`:

```properties
audit.mock.enabled=false
python.api.url=http://localhost:8000/analyze
```
