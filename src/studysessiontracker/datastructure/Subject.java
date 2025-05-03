package studysessiontracker.datastructure;

public enum Subject {
    MATH("Math"),
    PHYSICS("Physics"),
    CHEMISTRY("Chemistry"),
    ENGLISH("English"),
    ART("Art"),
    History("History");

    private final String displayName;

    Subject(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}