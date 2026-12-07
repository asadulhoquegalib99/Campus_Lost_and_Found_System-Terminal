public abstract class Item {
    protected int id;
    protected String name;
    protected String category;
    protected String location;
    protected String date;
    protected String description;
    protected String reportedBy;
    protected String status;

    public Item(int id, String name, String category, String location, String date, String description, String reportedBy) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.location = location;
        this.date = date;
        this.description = description;
        this.reportedBy = reportedBy;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getLocation() { return location; }
    public String getDate() { return date; }
    public String getDescription() { return description; }
    public String getReportedBy() { return reportedBy; }
    public String getStatus() { return status; }

    public void setStatus(String status) {
        this.status = status;
    }
}