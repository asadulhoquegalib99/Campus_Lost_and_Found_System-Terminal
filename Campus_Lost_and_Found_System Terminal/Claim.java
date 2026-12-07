public class Claim {
    private int claimId;
    private int itemId;
    private String claimantUsername;
    private String proofDetails;
    private String status;

    public Claim(int claimId, int itemId, String claimantUsername, String proofDetails) {
        this.claimId = claimId;
        this.itemId = itemId;
        this.claimantUsername = claimantUsername;
        this.proofDetails = proofDetails;
        this.status = "PENDING";
    }

    public int getClaimId() { return claimId; }
    public int getItemId() { return itemId; }
    public String getClaimantUsername() { return claimantUsername; }
    public String getProofDetails() { return proofDetails; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public void approve() { this.status = "APPROVED"; }
}