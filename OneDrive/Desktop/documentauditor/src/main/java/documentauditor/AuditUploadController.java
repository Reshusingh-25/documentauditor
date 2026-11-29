package documentauditor;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.ResponseEntity;
import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api/audits")
public class AuditUploadController {

    @PostMapping("/upload")
    public ResponseEntity<?> uploadPDF(
            @RequestParam("file") MultipartFile file) throws IOException {

        if (file.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Please upload a file"));
        }

        if (file.getSize() > 10 * 1024 * 1024) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "File size must be under 10 MB"));
        }

        String fileName = file.getOriginalFilename();

        if (fileName == null || !fileName.toLowerCase().endsWith(".pdf")) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Only PDF files are allowed"));
        }

        byte[] header = file.getInputStream().readNBytes(5);

        if (!new String(header).equals("%PDF-")) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Invalid PDF file"));
        }

        return ResponseEntity.ok(
                Map.of(
                        "message", "PDF uploaded successfully",
                        "fileName", fileName,
                        "size", file.getSize(),
                        "status", "UPLOADED"
                )
        );
    }
}