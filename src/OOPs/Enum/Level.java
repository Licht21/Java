package OOPs.Enum;

public enum Level {

    STANDART("Standart"),
    PREMIUM("Premium"),
    VIP("VIP");

    private String description;

    Level(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
