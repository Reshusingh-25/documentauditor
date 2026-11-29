
package documentauditor;

import documentauditor.dto.AuditResultDTO;
import documentauditor.service.AuditClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class AuditDashboardController {

    @Autowired
    private AuditClientService auditClientService;

    @GetMapping("/dashboard")
    public String showDashboard() {
        return "dashboard";
    }

    @PostMapping("/dashboard/upload")
    public String uploadAndAudit(@RequestParam("file") MultipartFile file, Model model) {
        if (file.isEmpty() || !file.getOriginalFilename().toLowerCase().endsWith(".pdf")) {
            model.addAttribute("error", "Please upload a valid PDF file.");
            return "dashboard";
        }
        try {
            AuditResultDTO result = auditClientService.analyzeDocument(file);
            model.addAttribute("result", result);
        } catch (Exception e) {
            model.addAttribute("error", "Audit failed: " + e.getMessage());
        }
        return "dashboard";
    }
}
