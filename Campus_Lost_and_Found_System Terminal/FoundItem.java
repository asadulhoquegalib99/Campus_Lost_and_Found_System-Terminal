public class FoundItem extends Item {
    private String custody;  

    public FoundItem(int id, String name, String category, String location, String date, String description, String reportedBy, String custody) {
        super(id, name, category, location, date, description, reportedBy);
        this.status = "FOUND";
        this.custody = custody;
    }

    public String getCustody() {
        return custody;
    }

    public void setCustody(String custody) {
        this.custody = custody;
    }
}