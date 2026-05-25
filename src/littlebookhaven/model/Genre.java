package littlebookhaven.model;

/**
 * Enum representing available book genres in The Little Book Haven.
 */
public enum Genre {
    FICTION("Fiction"),
    NON_FICTION("Non-Fiction"),
    MYSTERY("Mystery"),
    SCIENCE_FICTION("Science Fiction"),
    CHILDREN("Children's Literature"),
    BIOGRAPHY("Biography"),
    HISTORY("History"),
    SELF_HELP("Self-Help"),
    ROMANCE("Romance"),
    THRILLER("Thriller");

    private final String displayName;

    Genre(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }

    // Parse from display name string
    public static Genre fromDisplayName(String name) {
        for (Genre g : values()) {
            if (g.displayName.equalsIgnoreCase(name) || g.name().equalsIgnoreCase(name)) {
                return g;
            }
        }
        return FICTION; // default
    }
}
