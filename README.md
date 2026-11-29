Autonomous Document Intelligence & Compliance Auditor

An intelligent document auditing system designed to analyze PDF documents, identify compliance issues, and display audit results in an easy-to-understand dashboard.

Overview

The Autonomous Document Intelligence & Compliance Auditor helps users review documents against compliance requirements. It accepts PDF files, validates uploaded documents, and displays audit findings with their status, evidence, and page numbers.

The system aims to make document auditing faster, clearer, and more organized.

Features

- PDF document upload
- File type validation
- Backend API for handling uploaded documents
- Compliance audit results dashboard
- PASS, FAIL, and REVIEW status indicators
- Findings table with evidence and page numbers
- Mock audit response for testing
- Integration-ready backend for AI-powered document analysis

Project Workflow

1. User uploads a PDF document.
2. Java Spring Boot backend receives the uploaded file.
3. Backend validates the PDF.
4. Audit results are processed and returned.
5. Dashboard displays the compliance status.
6. User reviews findings, evidence, and page numbers.

Audit Status

Status| Description
PASS| Requirement successfully verified
FAIL| Compliance requirement not satisfied
REVIEW| Further manual review required

Sample Audit Results

Compliance Check| Status| Page| Finding
Data Privacy Clause| PASS| 1| GDPR and data retention section identified
Authorized Signatory| FAIL| 3| Official date and seal missing
Payment Terms & Penalty| REVIEW| 2| Net 45 differs from standard 30-day policy
Document Encryption & Metadata| PASS| 1| PDF structure and metadata verified

Technologies Used

- Java
- Spring Boot
- REST API
- PDF validation
- HTML, CSS, JavaScript (Dashboard)
- Postman (API testing)
- Git & GitHub

Backend API

Upload Document

Endpoint: "POST /api/audits/upload"

This endpoint accepts a PDF file, validates the uploaded document, and returns the audit response.

Request

- Method: POST
- Content-Type: multipart/form-data
- File: PDF document

Dashboard

The dashboard provides a visual representation of audit results, including:

- Total compliance checks
- PASS count
- FAIL count
- REVIEW count
- Detailed findings
- Evidence descriptions
- Document page references

My Contribution — Member 3

- Developed the Java Spring Boot backend.
- Created the PDF upload API.
- Implemented PDF file validation.
- Prepared mock API responses for audit testing.
- Developed the audit results dashboard.
- Tested API endpoints using Postman.
- Prepared backend for integration with the AI audit service.

Future Enhancements

- Integration with the actual Python AI audit service
- Automated document analysis
- Real-time audit results
- Improved compliance detection
- Support for additional document formats

Team Project

This project is developed collaboratively as a team, with different members responsible for backend development, AI document analysis, and related components.

---

Autonomous Document Intelligence & Compliance Auditor — making document compliance review smarter and easier.
