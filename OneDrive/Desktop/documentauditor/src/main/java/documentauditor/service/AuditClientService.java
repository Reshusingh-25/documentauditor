
package documentauditor.service;

import documentauditor.dto.AuditResultDTO;
import documentauditor.dto.FindingDTO;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;

@Service
public class AuditClientService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String PYTHON_API_URL = "http://localhost:8000/api/analyze";
    private final boolean useMock = true;

    public AuditResultDTO analyzeDocument(MultipartFile file) throws Exception {
        if (useMock) {
            return getMockAuditResult(file.getOriginalFilename());
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        ByteArrayResource fileResource = new ByteArrayResource(file.getBytes()) {
            @Override
            public String getFilename() {
                return file.getOriginalFilename();
            }
        };

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", fileResource);

        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);
        ResponseEntity<AuditResultDTO> response = restTemplate.postForEntity(
                PYTHON_API_URL, requestEntity, AuditResultDTO.class);

        return response.getBody();
    }

    private AuditResultDTO getMockAuditResult(String fileName) {
        AuditResultDTO result = new AuditResultDTO();
        result.setFileName(fileName != null ? fileName : "sample_compliance_test.pdf");
        result.setOverallStatus("REVIEW REQUIRED");
        result.setSummary("Document scanned successfully. 2 rules passed, 1 critical compliance failure found, and 1 clause needs manual review.");
        result.setPassCount(2);
        result.setFailCount(1);
        result.setReviewCount(1);

        result.setFindings(Arrays.asList(
            new FindingDTO("Data Privacy Clause", "PASS", 1, "Section 2.1 explicitly defines GDPR & data retention policy."),
            new FindingDTO("Authorized Signatory", "FAIL", 3, "Signature block on page 3 is missing official date and seal."),
            new FindingDTO("Payment Terms & Penalty", "REVIEW", 2, "Clause 4 mentions 'net 45 days' which differs from standard 30-day policy."),
            new FindingDTO("Document Encryption & Metadata", "PASS", 1, "PDF structure and author metadata verified.")
        ));
        return result;
    }
}