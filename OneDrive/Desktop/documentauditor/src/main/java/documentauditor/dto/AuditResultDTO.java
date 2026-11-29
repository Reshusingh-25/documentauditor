
package documentauditor.dto;

import java.util.List;

public class AuditResultDTO {
    private String fileName;
    private String overallStatus;
    private String summary;
    private int passCount;
    private int failCount;
    private int reviewCount;
    private List<FindingDTO> findings;

    public AuditResultDTO() {}

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }
    public String getOverallStatus() { return overallStatus; }
    public void setOverallStatus(String overallStatus) { this.overallStatus = overallStatus; }
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    public int getPassCount() { return passCount; }
    public void setPassCount(int passCount) { this.passCount = passCount; }
    public int getFailCount() { return failCount; }
    public void setFailCount(int failCount) { this.failCount = failCount; }
    public int getReviewCount() { return reviewCount; }
    public void setReviewCount(int reviewCount) { this.reviewCount = reviewCount; }
    public List<FindingDTO> getFindings() { return findings; }
    public void setFindings(List<FindingDTO> findings) { this.findings = findings; }
}