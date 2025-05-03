package studysessiontracker.datastructure;

public enum StudyType {
    LECTURE("Lecture"),
    SELF_STUDY("Self study"),
    GROUP_STUDY("Group study"),
    PRACTICE("Practice");

    private final String displayName;

    StudyType(String displayName) {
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