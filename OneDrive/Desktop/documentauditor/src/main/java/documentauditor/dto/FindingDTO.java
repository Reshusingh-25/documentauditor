package documentauditor.dto;

public class FindingDTO {
    private String ruleName;
    private String status;   // PASS, FAIL, REVIEW
    private int pageNumber;
    private String evidence;

    public FindingDTO() {}

    public FindingDTO(String ruleName, String status, int pageNumber, String evidence) {
        this.ruleName = ruleName;
        this.status = status;
        this.pageNumber = pageNumber;
        this.evidence = evidence;
    }

    public String getRuleName() { return ruleName; }
    public void setRuleName(String ruleName) { this.ruleName = ruleName; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public int getPageNumber() { return pageNumber; }
    public void setPageNumber(int pageNumber) { this.pageNumber = pageNumber; }
    public String getEvidence() { return evidence; }
    public void setEvidence(String evidence) { this.evidence = evidence; }
}